package me.zhengjie.modules.workflow.service.dto;

import lombok.Data;

/**
 * 流程定义查询条件
 * @author zhengjie
 * @date 2024-01-01
 */
@Data
public class WorkflowDefinitionCriteria {

    private String name;

    private String key;

    private Boolean enabled;

    private Long tenantId;
}
