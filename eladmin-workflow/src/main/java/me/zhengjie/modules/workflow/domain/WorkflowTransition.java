package me.zhengjie.modules.workflow.domain;

import lombok.Data;

import javax.persistence.*;
import java.io.Serializable;

/**
 * 工作流流转
 * @author zhengjie
 * @date 2024-01-01
 */
@Data
@Entity
@Table(name = " workflow_transition")
public class WorkflowTransition implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * 流转名称
     */
    private String name;

    /**
     * 流转条件表达式
     */
    private String conditionExpression;

    /**
     * 源节点
     */
    @ManyToOne
    @JoinColumn(name = "source_node_id")
    private WorkflowNode sourceNode;

    /**
     * 目标节点
     */
    @ManyToOne
    @JoinColumn(name = "target_node_id")
    private WorkflowNode targetNode;
}
