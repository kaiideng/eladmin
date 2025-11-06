package me.zhengjie.modules.workflow.service.dto;

import lombok.Data;

/**
 * 表单字段权限DTO
 * @author zhengjie
 * @date 2024-01-01
 */
@Data
public class FormFieldPermissionDto {

    private Long id;

    private String fieldName;

    private String fieldKey;

    private String permissionType;
}
