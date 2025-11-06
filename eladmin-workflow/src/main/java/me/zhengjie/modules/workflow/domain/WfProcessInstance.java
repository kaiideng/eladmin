package me.zhengjie.modules.workflow.domain;

import lombok.Data;
import me.zhengjie.base.BaseEntity;

import javax.persistence.*;
import java.util.Date;

/**
 * 流程实例
 * @author zhengjie
 * @date 2024-01-01
 */
@Data
@Entity
@Table(name = "wf_process_instance")
public class WfProcessInstance extends BaseEntity {

    /**
     * 实例ID
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * 流程定义ID
     */
    private Long processId;

    /**
     * 流程定义版本
     */
    private Integer version;

    /**
     * 实例名称
     */
    private String name;

    /**
     * 业务ID
     */
    private String businessKey;

    /**
     * 业务类型
     */
    private String businessType;

    /**
     * 状态 (running:运行中, completed:已完成, suspended:已挂起, terminated:已终止)
     */
    private String status;

    /**
     * 发起人
     */
    private String startBy;

    /**
     * 发起时间
     */
    private Date startTime;

    /**
     * 结束时间
     */
    private Date endTime;

    /**
     * 当前节点
     */
    private String currentNode;

    /**
     * 流程变量
     */
    @Lob
    private String variables;
}
