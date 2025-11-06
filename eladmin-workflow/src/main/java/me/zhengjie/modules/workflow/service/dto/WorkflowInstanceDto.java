package me.zhengjie.modules.workflow.service.dto;

import lombok.Data;

import java.time.LocalDateTime;

/**
 * 流程实例DTO
 * @author zhengjie
 * @date 2024-01-01
 */
@Data
public class WorkflowInstanceDto {

    private Long id;

    private String name;

    private String businessId;

    private String businessType;

    private String currentNodeName;

    private String status;

    private Long initiatorId;

    private String initiatorName;

    private Long tenantId;

    private LocalDateTime createTime;

    private LocalDateTime updateTime;
}
