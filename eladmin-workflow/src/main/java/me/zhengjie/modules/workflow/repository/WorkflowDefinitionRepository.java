package me.zhengjie.modules.workflow.repository;

import me.zhengjie.modules.workflow.domain.WorkflowDefinition;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import java.util.List;

/**
 * @author zhengjie
 * @date 2024-01-01
 */
public interface WorkflowDefinitionRepository extends JpaRepository<WorkflowDefinition, Long>, JpaSpecificationExecutor<WorkflowDefinition> {

    /**
     * 根据key和租户ID查询最新版本的流程定义
     * @param key 流程标识
     * @param tenantId 租户ID
     * @return 流程定义
     */
    WorkflowDefinition findTopByKeyAndTenantIdOrderByVersionDesc(String key, Long tenantId);

    /**
     * 根据key查询所有版本的流程定义
     * @param key 流程标识
     * @return 流程定义列表
     */
    List<WorkflowDefinition> findByKeyOrderByVersionDesc(String key);

    /**
     * 根据租户ID查询启用的流程定义
     * @param tenantId 租户ID
     * @return 流程定义列表
     */
    List<WorkflowDefinition> findByTenantIdAndEnabledTrue(Long tenantId);
}
