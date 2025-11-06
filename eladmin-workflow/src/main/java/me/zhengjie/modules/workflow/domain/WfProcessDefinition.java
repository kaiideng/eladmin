package me.zhengjie.modules.workflow.domain;

import lombok.Data;
import me.zhengjie.base.BaseEntity;

import javax.persistence.*;
import java.util.Date;

/**
 * 工作流定义
 * @author zhengjie
 * @date 2024-01-01
 */
@Data
@Entity
@Table(name = "wf_process_definition")
public class WfProcessDefinition extends BaseEntity {

    /**
     * 流程ID
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * 流程名称
     */
    private String name;

    /**
     * 流程标识
     */
    private String key;

    /**
     * 流程版本
     */
    private Integer version;

    /**
     * 流程描述
     */
    private String description;

    /**
     * 流程状态 (0:草稿, 1:激活, 2:停用)
     */
    private Integer status;

    /**
     * 流程定义JSON
     */
    @Lob
    private String definitionJson;

    /**
     * 表单ID
     */
    private Long formId;

    /**
     * 表单配置
     */
    @Lob
    private String formConfig;

    /**
     * 最新版本标识
     */
    private Boolean latest;

    /**
     * 部署时间
     */
    private Date deployTime;

    /**
     * 部署人
     */
    private String deployBy;
}
