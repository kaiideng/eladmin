package me.zhengjie.modules.workflow.service.dto;

import lombok.Data;

import java.util.List;

/**
 * 流程节点DTO
 * @author zhengjie
 * @date 2024-01-01
 */
@Data
public class WorkflowNodeDto {

    private Long id;

    private String name;

    private String key;

    private String type;

    private Integer sort;

    private List<NodePermissionDto> permissions;

    private List<FormFieldPermissionDto> fieldPermissions;

    private List<WorkflowTransitionDto> outgoingTransitions;
}
