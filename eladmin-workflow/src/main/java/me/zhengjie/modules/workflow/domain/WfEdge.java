package me.zhengjie.modules.workflow.domain;

import lombok.Data;
import me.zhengjie.base.BaseEntity;

import javax.persistence.*;

/**
 * 流程连线
 * @author zhengjie
 * @date 2024-01-01
 */
@Data
@Entity
@Table(name = "wf_edge")
public class WfEdge extends BaseEntity {

    /**
     * 连线ID
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * 流程定义ID
     */
    private Long processId;

    /**
     * 源节点ID
     */
    private Long sourceNodeId;

    /**
     * 目标节点ID
     */
    private Long targetNodeId;

    /**
     * 连线名称
     */
    private String name;

    /**
     * 条件表达式
     */
    private String condition;

    /**
     * 排序
     */
    private Integer sort;
}
