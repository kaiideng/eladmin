package me.zhengjie.modules.workflow.service.dto;

import lombok.Data;

import java.time.LocalDateTime;

/**
 * 流程历史DTO
 * @author zhengjie
 * @date 2024-01-01
 */
@Data
public class WorkflowHistoryDto {

    private Long id;

    private String nodeName;

    private Long handlerId;

    private String handlerName;

    private String action;

    private String comment;

    private LocalDateTime handleTime;

    private String variables;
}
