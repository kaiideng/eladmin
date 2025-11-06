package me.zhengjie.modules.workflow.service.dto;

import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import java.util.Map;

/**
 * 完成任务DTO
 * @author zhengjie
 * @date 2024-01-01
 */
@Data
public class CompleteTaskDto {

    @NotNull(message = "流程实例ID不能为空")
    private Long instanceId;

    @NotBlank(message = "处理动作不能为空")
    private String action;

    private String comment;

    private Map<String, Object> variables;

    @NotNull(message = "用户ID不能为空")
    private Long userId;
}
