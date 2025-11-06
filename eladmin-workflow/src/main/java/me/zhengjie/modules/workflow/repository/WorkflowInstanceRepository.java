package me.zhengjie.modules.workflow.repository;

import me.zhengjie.modules.workflow.domain.WorkflowInstance;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import java.util.List;

/**
 * @author zhengjie
 * @date 2024-01-01
 */
public interface WorkflowInstanceRepository extends JpaRepository<WorkflowInstance, Long>, JpaSpecificationExecutor<WorkflowInstance> {

    /**
     * 根据业务ID和业务类型查询流程实例
     * @param businessId 业务ID
     * @param businessType 业务类型
     * @return 流程实例
     */
    WorkflowInstance findByBusinessIdAndBusinessType(String businessId, String businessType);

    /**
     * 根据租户ID查询流程实例
     * @param tenantId 租户ID
     * @return 流程实例列表
     */
    List<WorkflowInstance> findByTenantId(Long tenantId);

    /**
     * 根据当前节点ID查询流程实例
     * @param nodeId 节点ID
     * @return 流程实例列表
     */
    List<WorkflowInstance> findByCurrentNodeId(Long nodeId);
}
