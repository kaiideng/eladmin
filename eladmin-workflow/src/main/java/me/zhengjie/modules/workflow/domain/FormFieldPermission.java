package me.zhengjie.modules.workflow.domain;

import lombok.Data;

import javax.persistence.*;
import java.io.Serializable;

/**
 * 表单字段权限
 * @author zhengjie
 * @date 2024-01-01
 */
@Data
@Entity
@Table(name = " workflow_form_field_permission")
public class FormFieldPermission implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * 字段名称
     */
    private String fieldName;

    /**
     * 字段标识
     */
    private String fieldKey;

    /**
     * 权限类型：read(只读), write(可写), hidden(隐藏)
     */
    private String permissionType;

    /**
     * 节点
     */
    @ManyToOne
    @JoinColumn(name = "node_id")
    private WorkflowNode node;
}
