package me.zhengjie.modules.workflow.domain;

import lombok.Data;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import javax.persistence.*;
import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.Set;

/**
 * 工作流实例
 * @author zhengjie
 * @date 2024-01-01
 */
@Data
@Entity
@Table(name = " workflow_instance")
public class WorkflowInstance implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * 流程定义
     */
    @ManyToOne
    @JoinColumn(name = " workflow_definition_id")
    private WorkflowDefinition workflowDefinition;

    /**
     * 实例名称
     */
    private String name;

    /**
     * 业务ID
     */
    private String businessId;

    /**
     * 业务类型
     */
    private String businessType;

    /**
     * 当前节点
     */
    @ManyToOne
    @JoinColumn(name = "current_node_id")
    private WorkflowNode currentNode;

    /**
     * 流程状态：running(运行中), completed(已完成), terminated(已终止)
     */
    private String status;

    /**
     * 发起人ID
     */
    private Long initiatorId;

    /**
     * 租户ID
     */
    private Long tenantId;

    /**
     * 流程变量
     */
    private String variables;

    /**
     * 创建时间
     */
    @CreationTimestamp
    @Column(name = "create_time")
    private LocalDateTime createTime;

    /**
     * 更新时间
     */
    @UpdateTimestamp
    @Column(name = "update_time")
    private LocalDateTime updateTime;

    /**
     * 流程历史
     */
    @OneToMany(mappedBy = "instance", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private Set<WorkflowHistory> histories;
}
