package me.zhengjie.modules.workflow.service.dto;

import lombok.Data;

/**
 * 节点权限DTO
 * @author zhengjie
 * @date 2024-01-01
 */
@Data
public class NodePermissionDto {

    private Long id;

    private String type;

    private Long value;

    private String valueName;
}
