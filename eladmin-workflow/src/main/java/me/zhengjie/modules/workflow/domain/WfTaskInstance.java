package me.zhengjie.modules.workflow.domain;

import lombok.Data;
import me.zhengjie.base.BaseEntity;

import javax.persistence.*;
import java.util.Date;

/**
 * 任务实例
 * @author zhengjie
 * @date 2024-01-01
 */
@Data
@Entity
@Table(name = "wf_task_instance")
public class WfTaskInstance extends BaseEntity {

    /**
     * 任务ID
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * 实例ID
     */
    private Long instanceId;

    /**
     * 节点ID
     */
    private Long nodeId;

    /**
     * 节点名称
     */
    private String nodeName;

    /**
     * 任务名称
     */
    private String name;

    /**
     * 执行者
     */
    private String assignee;

    /**
     * 状态 (pending:待处理, completed:已完成, rejected:已拒绝, canceled:已取消)
     */
    private String status;

    /**
     * 开始时间
     */
    private Date startTime;

    /**
     * 结束时间
     */
    private Date endTime;

    /**
     * 处理意见
     */
    private String comment;

    /**
     * 处理结果
     */
    private String result;

    /**
     * 任务变量
     */
    @Lob
    private String variables;
}
