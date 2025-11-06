package me.zhengjie.modules.workflow.service.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.alibaba.fastjson2.JSON;
import me.zhengjie.modules.system.domain.User;
import me.zhengjie.modules.system.service.DeptService;
import me.zhengjie.modules.system.service.RoleService;
import me.zhengjie.modules.system.service.UserService;
import me.zhengjie.modules.workflow.domain.*;
import me.zhengjie.modules.workflow.mapper.WorkflowMapper;
import me.zhengjie.modules.workflow.repository.WorkflowDefinitionRepository;
import me.zhengjie.modules.workflow.repository.WorkflowInstanceRepository;
import me.zhengjie.modules.workflow.service.WorkflowService;
import me.zhengjie.modules.workflow.service.dto.*;
import org.springframework.stereotype.Service;\nimport org.springframework.transaction.annotation.Transactional;

import java.util.*;
import java.util.stream.Collectors;

/**
 * 工作流服务实现
 * @author zhengjie
 * @date 2024-01-01
 */
@Service
@Transactional(rollbackFor = Exception.class)
public class WorkflowServiceImpl implements WorkflowService {

    private final WorkflowDefinitionRepository workflowDefinitionRepository;
    private final WorkflowInstanceRepository workflowInstanceRepository;
    private final WorkflowMapper workflowMapper;
    private final UserService userService;
    private final RoleService roleService;
    private final DeptService deptService;

    public WorkflowServiceImpl(WorkflowDefinitionRepository workflowDefinitionRepository,
                               WorkflowInstanceRepository workflowInstanceRepository,
                               WorkflowMapper workflowMapper,
                               UserService userService,
                               RoleService roleService,
                               DeptService deptService) {
        this.workflowDefinitionRepository = workflowDefinitionRepository;
        this.workflowInstanceRepository = workflowInstanceRepository;
        this.workflowMapper = workflowMapper;
        this.userService = userService;
        this.roleService = roleService;
        this.deptService = deptService;
    }

    @Override
    public WorkflowDefinition deployWorkflow(WorkflowDefinitionDto workflowDefinitionDto) {
        // 检查是否已有相同key的流程定义
        WorkflowDefinition existingDefinition = workflowDefinitionRepository.findTopByKeyAndTenantIdOrderByVersionDesc(
                workflowDefinitionDto.getKey(), workflowDefinitionDto.getTenantId());

        Integer newVersion = 1;
        if (existingDefinition != null) {
            newVersion = existingDefinition.getVersion() + 1;
        }

        WorkflowDefinition workflowDefinition = workflowMapper.toEntity(workflowDefinitionDto);
        workflowDefinition.setVersion(newVersion);
        workflowDefinition.setEnabled(true);

        // 设置节点与流程定义的关联
        if (CollUtil.isNotEmpty(workflowDefinition.getNodes())) {
            workflowDefinition.getNodes().forEach(node -> {
                node.setWorkflowDefinition(workflowDefinition);
                // 设置节点权限与节点的关联
                if (CollUtil.isNotEmpty(node.getPermissions())) {
                    node.getPermissions().forEach(permission -> permission.setNode(node));
                }
                // 设置表单字段权限与节点的关联
                if (CollUtil.isNotEmpty(node.getFieldPermissions())) {
                    node.getFieldPermissions().forEach(fieldPermission -> fieldPermission.setNode(node));
                }
            });
        }

        return workflowDefinitionRepository.save(workflowDefinition);
    }

    @Override
    public WorkflowInstance startWorkflow(StartWorkflowDto startWorkflowDto) {
        // 获取最新版本的流程定义
        WorkflowDefinition workflowDefinition = workflowDefinitionRepository.findTopByKeyAndTenantIdOrderByVersionDesc(
                startWorkflowDto.getWorkflowKey(), startWorkflowDto.getTenantId());

        if (workflowDefinition == null || !workflowDefinition.getEnabled()) {
            throw new RuntimeException("流程定义不存在或已禁用");
        }

        // 找到开始节点
        WorkflowNode startNode = workflowDefinition.getNodes().stream()
                .filter(node -> "start".equals(node.getType()))
                .findFirst()
                .orElseThrow(() -> new RuntimeException("流程定义中没有开始节点"));

        // 创建流程实例
        WorkflowInstance workflowInstance = new WorkflowInstance();
        workflowInstance.setWorkflowDefinition(workflowDefinition);
        workflowInstance.setName(StrUtil.isBlank(startWorkflowDto.getInstanceName()) ? workflowDefinition.getName() : startWorkflowDto.getInstanceName());
        workflowInstance.setBusinessId(startWorkflowDto.getBusinessId());
        workflowInstance.setBusinessType(startWorkflowDto.getBusinessType());
        workflowInstance.setCurrentNode(startNode);
        workflowInstance.setStatus("running");
        workflowInstance.setInitiatorId(SecurityUtils.getCurrentUserId());
        workflowInstance.setTenantId(startWorkflowDto.getTenantId());
        workflowInstance.setVariables(JSON.toJSONString(startWorkflowDto.getVariables()));

        // 创建流程历史
        WorkflowHistory history = new WorkflowHistory();
        history.setInstance(workflowInstance);
        history.setNode(startNode);
        history.setHandlerId(SecurityUtils.getCurrentUserId());
        history.setHandlerName(SecurityUtils.getCurrentUsername());
        history.setAction("start");
        history.setComment("流程启动");
        history.setVariables(JSON.toJSONString(startWorkflowDto.getVariables()));

        workflowInstance.setHistories(Collections.singleton(history));

        return workflowInstanceRepository.save(workflowInstance);
    }

    @Override
    public WorkflowInstance completeTask(CompleteTaskDto completeTaskDto) {
        // 获取流程实例
        WorkflowInstance workflowInstance = workflowInstanceRepository.findById(completeTaskDto.getInstanceId())
                .orElseThrow(() -> new RuntimeException("流程实例不存在"));

        // 检查用户是否有权限处理该任务
        checkTaskPermission(workflowInstance.getCurrentNode(), completeTaskDto.getUserId());

        // 创建流程历史
        WorkflowHistory history = new WorkflowHistory();
        history.setInstance(workflowInstance);
        history.setNode(workflowInstance.getCurrentNode());
        history.setHandlerId(completeTaskDto.getUserId());
        history.setHandlerName(userService.findById(completeTaskDto.getUserId()).getUsername());
        history.setAction(completeTaskDto.getAction());
        history.setComment(completeTaskDto.getComment());
        history.setVariables(JSON.toJSONString(completeTaskDto.getVariables()));

        workflowInstance.getHistories().add(history);

        // 处理流程流转
        if ("approve".equals(completeTaskDto.getAction())) {
            // 找到下一个节点
            WorkflowNode nextNode = findNextNode(workflowInstance.getCurrentNode(), completeTaskDto.getVariables());
            if (nextNode != null) {
                workflowInstance.setCurrentNode(nextNode);
                // 检查是否是结束节点
                if ("end".equals(nextNode.getType())) {
                    workflowInstance.setStatus("completed");
                }
            } else {
                // 没有下一个节点，流程结束
                workflowInstance.setStatus("completed");
            }
        } else if ("reject".equals(completeTaskDto.getAction())) {
            // 流程拒绝，结束流程
            workflowInstance.setStatus("terminated");
        } else if ("terminate".equals(completeTaskDto.getAction())) {
            // 终止流程
            workflowInstance.setStatus("terminated");
        }

        // 更新流程变量
        Map<String, Object> variables = JSON.parseObject(workflowInstance.getVariables(), Map.class);
        if (CollUtil.isNotEmpty(completeTaskDto.getVariables())) {
            variables.putAll(completeTaskDto.getVariables());
            workflowInstance.setVariables(JSON.toJSONString(variables));
        }

        return workflowInstanceRepository.save(workflowInstance);
    }

    @Override
    public List<WorkflowDefinitionDto> queryWorkflowDefinitions(WorkflowDefinitionCriteria criteria) {
        // 实现查询逻辑
        return null;
    }

    @Override
    public List<WorkflowInstanceDto> queryWorkflowInstances(WorkflowInstanceCriteria criteria) {
        // 实现查询逻辑
        return null;
    }

    @Override
    public WorkflowInstanceDetailDto getWorkflowInstanceDetail(Long instanceId) {
        // 实现查询逻辑
        return null;
    }

    @Override
    public List<TaskDto> getTodoTasks(Long userId) {
        // 实现查询逻辑
        return null;
    }

    @Override
    public Map<String, String> getFormFieldPermissions(Long instanceId, Long userId) {
        // 获取流程实例
        WorkflowInstance workflowInstance = workflowInstanceRepository.findById(instanceId)
                .orElseThrow(() -> new RuntimeException("流程实例不存在"));

        // 检查用户是否有权限
        checkTaskPermission(workflowInstance.getCurrentNode(), userId);

        // 获取表单字段权限
        Map<String, String> permissions = new HashMap<>();
        if (CollUtil.isNotEmpty(workflowInstance.getCurrentNode().getFieldPermissions())) {
            workflowInstance.getCurrentNode().getFieldPermissions().forEach(fieldPermission -> {
                permissions.put(fieldPermission.getFieldKey(), fieldPermission.getPermissionType());
            });
        }

        return permissions;
    }

    @Override
    public void terminateWorkflow(Long instanceId, Long userId) {
        // 实现终止流程逻辑
    }

    @Override
    public void transferTask(TransferTaskDto transferTaskDto) {
        // 实现转办任务逻辑
    }

    /**
     * 检查用户是否有权限处理任务
     * @param node 节点
     * @param userId 用户ID
     */
    private void checkTaskPermission(WorkflowNode node, Long userId) {
        if (CollUtil.isEmpty(node.getPermissions())) {
            // 没有设置权限，默认允许
            return;
        }

        User user = userService.findById(userId);
        Set<Long> userRoleIds = user.getRoles().stream().map(role -> role.getId()).collect(Collectors.toSet());
        Long userDeptId = user.getDept().getId();

        boolean hasPermission = false;

        for (NodePermission permission : node.getPermissions()) {
            if ("role".equals(permission.getType()) && userRoleIds.contains(permission.getValue())) {
                hasPermission = true;
                break;
            } else if ("dept".equals(permission.getType()) && Objects.equals(permission.getValue(), userDeptId)) {
                hasPermission = true;
                break;
            } else if ("user".equals(permission.getType()) && Objects.equals(permission.getValue(), userId)) {
                hasPermission = true;
                break;
            }
        }

        if (!hasPermission) {
            throw new RuntimeException("您没有权限处理该任务");
        }
    }

    /**
     * 找到下一个节点
     * @param currentNode 当前节点
     * @param variables 流程变量
     * @return 下一个节点
     */
    private WorkflowNode findNextNode(WorkflowNode currentNode, Map<String, Object> variables) {
        if (CollUtil.isEmpty(currentNode.getOutgoingTransitions())) {
            return null;
        }

        // 如果只有一个 outgoing transition，直接返回目标节点
        if (currentNode.getOutgoingTransitions().size() == 1) {
            return currentNode.getOutgoingTransitions().iterator().next().getTargetNode();
        }

        // 根据条件表达式判断走哪个流转
        for (WorkflowTransition transition : currentNode.getOutgoingTransitions()) {
            if (StrUtil.isBlank(transition.getConditionExpression())) {
                // 没有条件表达式，默认走第一个
                return transition.getTargetNode();
            }

            // 简单的表达式解析，实际项目中可以使用SpEL或其他表达式引擎
            boolean conditionMet = evaluateCondition(transition.getConditionExpression(), variables);
            if (conditionMet) {
                return transition.getTargetNode();
            }
        }

        return null;
    }

    /**
     * 评估条件表达式
     * @param expression 表达式
     * @param variables 变量
     * @return 是否满足条件
     */
    private boolean evaluateCondition(String expression, Map<String, Object> variables) {
        // 简单实现，实际项目中可以使用SpEL或其他表达式引擎
        // 示例：amount > 1000
        if (StrUtil.isBlank(expression)) {
            return true;
        }

        try {
            if (expression.contains(">")) {
                String[] parts = expression.split(">");
                String key = parts[0].trim();
                Double value = Double.parseDouble(parts[1].trim());
                return Double.parseDouble(variables.get(key).toString()) > value;
            } else if (expression.contains("<")) {
                String[] parts = expression.split("<");
                String key = parts[0].trim();
                Double value = Double.parseDouble(parts[1].trim());
                return Double.parseDouble(variables.get(key).toString()) < value;
            } else if (expression.contains("==")) {
                String[] parts = expression.split("==");
                String key = parts[0].trim();
                String value = parts[1].trim().replace("'", "").replace("\"", "");
                return variables.get(key).toString().equals(value);
            }
        } catch (Exception e) {
            // 表达式解析错误，默认返回false
            return false;
        }

        return false;
    }
}
