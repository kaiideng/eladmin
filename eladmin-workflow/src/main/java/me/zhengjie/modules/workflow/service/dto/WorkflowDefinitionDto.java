package me.zhengjie.modules.workflow.service.dto;

import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

/**
 * 流程定义DTO
 * @author zhengjie
 * @date 2024-01-01
 */
@Data
public class WorkflowDefinitionDto {

    private Long id;

    private String name;

    private String key;

    private Integer version;

    private String description;

    private Boolean enabled;

    private Long tenantId;

    private List<WorkflowNodeDto> nodes;

    private LocalDateTime createTime;

    private LocalDateTime updateTime;
}
