package me.zhengjie.modules.workflow.service.dto;

import lombok.Data;

/**
 * 流程实例查询条件
 * @author zhengjie
 * @date 2024-01-01
 */
@Data
public class WorkflowInstanceCriteria {

    private String businessId;

    private String businessType;

    private String status;

    private Long initiatorId;

    private Long tenantId;
}
