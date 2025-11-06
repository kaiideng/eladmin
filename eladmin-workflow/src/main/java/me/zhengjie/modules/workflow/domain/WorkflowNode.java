package me.zhengjie.modules.workflow.domain;

import lombok.Data;

import javax.persistence.*;
import java.io.Serializable;
import java.util.Set;

/**
 * 工作流节点
 * @author zhengjie
 * @date 2024-01-01
 */
@Data
@Entity
@Table(name = " workflow_node")
public class WorkflowNode implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * 节点名称
     */
    private String name;

    /**
     * 节点标识
     */
    private String key;

    /**
     * 节点类型：start(开始节点), approve(审批节点), condition(条件节点), end(结束节点)
     */
    private String type;

    /**
     * 排序
     */
    private Integer sort;

    /**
     * 流程定义
     */
    @ManyToOne
    @JoinColumn(name = " workflow_definition_id")
    private WorkflowDefinition workflowDefinition;

    /**
     * 节点权限
     */
    @OneToMany(mappedBy = "node", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private Set<NodePermission> permissions;

    /**
     * 表单字段权限
     */
    @OneToMany(mappedBy = "node", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private Set<FormFieldPermission> fieldPermissions;

    /**
     *  outgoing transitions
     */
    @OneToMany(mappedBy = "sourceNode", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private Set<WorkflowTransition> outgoingTransitions;

    /**
     * incoming transitions
     */
    @OneToMany(mappedBy = "targetNode", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private Set<WorkflowTransition> incomingTransitions;
}
