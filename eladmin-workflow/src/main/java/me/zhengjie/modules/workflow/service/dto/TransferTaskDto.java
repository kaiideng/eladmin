package me.zhengjie.modules.workflow.service.dto;

import lombok.Data;

import javax.validation.constraints.NotNull;

/**
 * 转办任务DTO
 * @author zhengjie
 * @date 2024-01-01
 */
@Data
public class TransferTaskDto {

    @NotNull(message = "流程实例ID不能为空")
    private Long instanceId;

    @NotNull(message = "目标用户ID不能为空")
    private Long targetUserId;

    @NotNull(message = "用户ID不能为空")
    private Long userId;
}
