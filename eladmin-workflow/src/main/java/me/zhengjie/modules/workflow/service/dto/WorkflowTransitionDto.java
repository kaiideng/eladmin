package me.zhengjie.modules.workflow.service.dto;

import lombok.Data;

/**
 * 流程流转DTO
 * @author zhengjie
 * @date 2024-01-01
 */
@Data
public class WorkflowTransitionDto {

    private Long id;

    private String name;

    private String conditionExpression;

    private Long targetNodeId;

    private String targetNodeName;
}
