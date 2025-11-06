package me.zhengjie.modules.workflow.domain;

import lombok.Data;
import me.zhengjie.base.BaseEntity;

import javax.persistence.*;

/**
 * 流程节点
 * @author zhengjie
 * @date 2024-01-01
 */
@Data
@Entity
@Table(name = "wf_node")
public class WfNode extends BaseEntity {

    /**
     * 节点ID
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * 流程定义ID
     */
    private Long processId;

    /**
     * 节点名称
     */
    private String name;

    /**
     * 节点类型 (start:开始节点, task:任务节点, gateway:网关, end:结束节点)
     */
    private String type;

    /**
     * 节点标识
     */
    private String key;

    /**
     * 节点配置JSON
     */
    @Lob
    private String config;

    /**
     * 排序
     */
    private Integer sort;
}
