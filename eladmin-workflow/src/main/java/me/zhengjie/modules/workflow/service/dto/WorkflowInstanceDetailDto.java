package me.zhengjie.modules.workflow.service.dto;

import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

/**
 * 流程实例详情DTO
 * @author zhengjie
 * @date 2024-01-01
 */
@Data
public class WorkflowInstanceDetailDto {

    private WorkflowInstanceDto instance;

    private WorkflowDefinitionDto definition;

    private List<WorkflowHistoryDto> history;

    private Map<String, String> formPermissions;
}
