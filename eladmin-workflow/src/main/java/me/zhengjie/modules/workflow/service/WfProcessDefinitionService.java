package me.zhengjie.modules.workflow.service;

import me.zhengjie.modules.workflow.domain.WfProcessDefinition;
import me.zhengjie.modules.workflow.service.dto.WfProcessDefinitionDto;
import me.zhengjie.modules.workflow.service.dto.WfProcessDefinitionQueryCriteria;

import org.springframework.data.domain.Pageable;

import java.util.Map;
import java.util.List;

/**
 * @author zhengjie
 * @date 2024-01-01
 */
public interface WfProcessDefinitionService {

    /**
     * 分页查询
     * @param criteria 条件
     * @param pageable 分页参数
     * @return /
     */
    Map<String,Object> queryAll(WfProcessDefinitionQueryCriteria criteria, Pageable pageable);

    /**
     * 查询所有
     * @param criteria 条件
     * @return /
     */
    List<WfProcessDefinitionDto> queryAll(WfProcessDefinitionQueryCriteria criteria);

    /**
     * 根据ID查询
     * @param id ID
     * @return /
     */
    WfProcessDefinitionDto findById(Long id);

    /**
     * 创建
     * @param resources /
     * @return /
     */
    WfProcessDefinitionDto create(WfProcessDefinition resources);

    /**
     * 编辑
     * @param resources /
     */
    void update(WfProcessDefinition resources);

    /**
     * 删除
     * @param ids /
     */
    void deleteAll(Long[] ids);

    /**
     * 部署流程
     * @param id 流程ID
     */
    void deploy(Long id);

    /**
     * 激活流程
     * @param id 流程ID
     */
    void activate(Long id);

    /**
     * 停用流程
     * @param id 流程ID
     */
    void suspend(Long id);

    /**
     * 获取最新版本
     * @param key 流程标识
     * @return /
     */
    WfProcessDefinitionDto getLatestVersion(String key);

    /**
     * 获取历史版本
     * @param key 流程标识
     * @return /
     */
    List<WfProcessDefinitionDto> getHistoryVersions(String key);
}
