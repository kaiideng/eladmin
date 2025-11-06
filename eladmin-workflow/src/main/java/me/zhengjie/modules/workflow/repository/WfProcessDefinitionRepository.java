package me.zhengjie.modules.workflow.repository;

import me.zhengjie.modules.workflow.domain.WfProcessDefinition;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.Optional;

/**
 * @author zhengjie
 * @date 2024-01-01
 */
public interface WfProcessDefinitionRepository extends JpaRepository<WfProcessDefinition, Long>, JpaSpecificationExecutor<WfProcessDefinition> {

    /**
     * 根据key查询最新版本
     * @param key 流程标识
     * @return 流程定义
     */
    Optional<WfProcessDefinition> findFirstByKeyAndLatestTrue(String key);

    /**
     * 根据key查询所有版本
     * @param key 流程标识
     * @return 流程定义列表
     */
    List<WfProcessDefinition> findByKeyOrderByVersionDesc(String key);
}
