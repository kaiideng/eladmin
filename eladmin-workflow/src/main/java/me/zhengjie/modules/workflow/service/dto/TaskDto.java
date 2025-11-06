package me.zhengjie.modules.workflow.service.dto;

import lombok.Data;

import java.time.LocalDateTime;

/**
 * 任务DTO
 * @author zhengjie
 * @date 2024-01-01
 */
@Data
public class TaskDto {

    private Long instanceId;

    private String instanceName;

    private String businessId;

    private String businessType;

    private String currentNodeName;

    private Long initiatorId;

    private String initiatorName;

    private LocalDateTime createTime;

    private LocalDateTime updateTime;
}
