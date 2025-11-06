package me.zhengjie.modules.workflow.service.dto;

import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import java.util.Map;

/**
 * 启动流程DTO
 * @author zhengjie
 * @date 2024-01-01
 */
@Data
public class StartWorkflowDto {

    @NotBlank(message = "流程标识不能为空")
    private String workflowKey;

    @NotBlank(message = "业务ID不能为空")
    private String businessId;

    @NotBlank(message = "业务类型不能为空")
    private String businessType;

    private String instanceName;

    private Map<String, Object> variables;

    @NotNull(message = "租户ID不能为空")
    private Long tenantId;
}
