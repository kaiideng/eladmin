package me.zhengjie.modules.workflow.service;

import me.zhengjie.modules.workflow.domain.WorkflowDefinition;
import me.zhengjie.modules.workflow.domain.WorkflowInstance;
import me.zhengjie.modules.workflow.service.dto.*;

import java.util.List;
import java.util.Map;

/**
 * 工作流服务接口
 * @author zhengjie
 * @date 2024-01-01
 */
public interface WorkflowService {

    /**
     * 部署流程定义
     * @param workflowDefinitionDto 流程定义DTO
     * @return 流程定义
     */
    WorkflowDefinition deployWorkflow(WorkflowDefinitionDto workflowDefinitionDto);

    /**
     * 启动流程实例
     * @param startWorkflowDto 启动流程DTO
     * @return 流程实例
     */
    WorkflowInstance startWorkflow(StartWorkflowDto startWorkflowDto);

    /**
     * 完成流程任务
     * @param completeTaskDto 完成任务DTO
     * @return 流程实例
     */
    WorkflowInstance completeTask(CompleteTaskDto completeTaskDto);

    /**
     * 查询流程定义
     * @param criteria  查询条件
     * @return 流程定义列表
     */
    List<WorkflowDefinitionDto> queryWorkflowDefinitions(WorkflowDefinitionCriteria criteria);

    /**
     * 查询流程实例
     * @param criteria  查询条件
     * @return 流程实例列表
     */
    List<WorkflowInstanceDto> queryWorkflowInstances(WorkflowInstanceCriteria criteria);

    /**
     * 获取流程实例详情
     * @param instanceId 流程实例ID
     * @return 流程实例详情
     */
    WorkflowInstanceDetailDto getWorkflowInstanceDetail(Long instanceId);

    /**
     * 获取当前用户的待办任务
     * @param userId 用户ID
     * @return 待办任务列表
     */
    List<TaskDto> getTodoTasks(Long userId);

    /**
     * 获取流程表单字段权限
     * @param instanceId 流程实例ID
     * @param userId 用户ID
     * @return 表单字段权限
     */
    Map<String, String> getFormFieldPermissions(Long instanceId, Long userId);

    /**
     * 终止流程实例
     * @param instanceId 流程实例ID
     * @param userId 操作用户ID
     */
    void terminateWorkflow(Long instanceId, Long userId);

    /**
     * 转办流程任务
     * @param transferTaskDto 转办任务DTO
     */
    void transferTask(TransferTaskDto transferTaskDto);
}
