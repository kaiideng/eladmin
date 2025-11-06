package me.zhengjie.modules.workflow.domain;

import lombok.Data;
import me.zhengjie.base.BaseEntity;

import javax.persistence.*;

/**
 * 流程表单关联
 * @author zhengjie
 * @date 2024-01-01
 */
@Data
@Entity
@Table(name = "wf_form_relation")
public class WfFormRelation extends BaseEntity {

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
     * 表单ID
     */
    private Long formId;

    /**
     * 表单字段
     */
    private String formField;

    /**
     * 流程变量
     */
    private String processVariable;

    /**
     * 关联类型 (input:输入, output:输出)
     */
    private String type;
}
