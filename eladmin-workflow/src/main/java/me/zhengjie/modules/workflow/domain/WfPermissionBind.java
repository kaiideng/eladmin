package me.zhengjie.modules.workflow.domain;

import lombok.Data;
import me.zhengjie.base.BaseEntity;

import javax.persistence.*;

/**
 * 流程权限绑定
 * @author zhengjie
 * @date 2024-01-01
 */
@Data
@Entity
@Table(name = "wf_permission_bind")
public class WfPermissionBind extends BaseEntity {

    /**
     * ID
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * 流程定义ID
     */
    private Long processId;

    /**
     * 节点ID
     */
    private Long nodeId;

    /**
     * 权限类型 (user:用户, role:角色, dept:部门)
     */
    private String permissionType;

    /**
     * 权限值
     */
    private String permissionValue;

    /**
     * 操作类型 (view:查看, edit:编辑, approve:审批)
     */
    private String operationType;
}
