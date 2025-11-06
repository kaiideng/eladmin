package me.zhengjie.modules.workflow.domain;

import lombok.Data;
import org.hibernate.annotations.CreationTimestamp;

import javax.persistence.*;
import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * 工作流历史
 * @author zhengjie
 * @date 2024-01-01
 */
@Data
@Entity
@Table(name = " workflow_history")
public class WorkflowHistory implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * 流程实例
     */
    @ManyToOne
    @JoinColumn(name = " workflow_instance_id")
    private WorkflowInstance instance;

    /**
     * 节点
     */
    @ManyToOne
    @JoinColumn(name = "node_id")
    private WorkflowNode node;

    /**
     * 处理人ID
     */
    private Long handlerId;

    /**
     * 处理人名称
     */
    private String handlerName;

    /**
     * 处理动作：approve(同意), reject(拒绝), transfer(转办), terminate(终止)
     */
    private String action;

    /**
     * 处理意见
     */
    private String comment;

    /**
     * 处理时间
     */
    @CreationTimestamp
    @Column(name = "handle_time")
    private LocalDateTime handleTime;

    /**
     * 流转变量
     */
    private String variables;
}
