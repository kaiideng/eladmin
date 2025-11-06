package me.zhengjie.modules.workflow.domain;

import lombok.Data;

import javax.persistence.*;
import java.io.Serializable;

/**
 * 节点权限
 * @author zhengjie
 * @date 2024-01-01
 */
@Data
@Entity
@Table(name = " workflow_node_permission")
public class NodePermission implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * 权限类型：role(角色), dept(部门), user(用户)
     */
    private String type;

    /**
     * 权限值：角色ID、部门ID或用户ID
     */
    private Long value;

    /**
     * 节点
     */
    @ManyToOne
    @JoinColumn(name = "node_id")
    private WorkflowNode node;
}
