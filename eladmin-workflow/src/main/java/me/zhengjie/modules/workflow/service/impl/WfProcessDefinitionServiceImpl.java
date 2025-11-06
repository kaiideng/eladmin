package me.zhengjie.modules.workflow.service.impl;

import me.zhengjie.modules.workflow.domain.WfProcessDefinition;
import me.zhengjie.modules.workflow.repository.WfProcessDefinitionRepository;
import me.zhengjie.modules.workflow.service.WfProcessDefinitionService;
import me.zhengjie.modules.workflow.service.dto.WfProcessDefinitionDto;
import me.zhengjie.modules.workflow.service.dto.WfProcessDefinitionQueryCriteria;
import me.zhengjie.modules.workflow.service.mapstruct.WfProcessDefinitionMapper;
import me.zhengjie.utils.PageUtil;
import me.zhengjie.utils.QueryHelp;
import me.zhengjie.utils.ValidationUtil;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Date;
import java.util.Map;
import java.util.List;
import java.util.Optional;

/**
 * @author zhengjie
 * @date 2024-01-01
 */
@Service
@Transactional
public class WfProcessDefinitionServiceImpl implements WfProcessDefinitionService {

    private final WfProcessDefinitionRepository processDefinitionRepository;
    private final WfProcessDefinitionMapper processDefinitionMapper;

    public WfProcessDefinitionServiceImpl(WfProcessDefinitionRepository processDefinitionRepository, WfProcessDefinitionMapper processDefinitionMapper) {
        this.processDefinitionRepository = processDefinitionRepository;
        this.processDefinitionMapper = processDefinitionMapper;
    }

    @Override
    @Transactional(readOnly = true)
    public Map<String, Object> queryAll(WfProcessDefinitionQueryCriteria criteria, Pageable pageable) {
        Page<WfProcessDefinition> page = processDefinitionRepository.findAll((root, criteriaQuery, criteriaBuilder) -> QueryHelp.getPredicate(root,criteria,criteriaBuilder),pageable);
        return PageUtil.toPage(page.map(processDefinitionMapper::toDto));
    }

    @Override
    @Transactional(readOnly = true)
    public List<WfProcessDefinitionDto> queryAll(WfProcessDefinitionQueryCriteria criteria) {
        return processDefinitionMapper.toDto(processDefinitionRepository.findAll((root, criteriaQuery, criteriaBuilder) -> QueryHelp.getPredicate(root,criteria,criteriaBuilder)));
    }

    @Override
    @Transactional(readOnly = true)
    public WfProcessDefinitionDto findById(Long id) {
        WfProcessDefinition processDefinition = processDefinitionRepository.findById(id).orElseGet(WfProcessDefinition::new);
        ValidationUtil.isNull(processDefinition.getId(),"WfProcessDefinition","id",id);
        return processDefinitionMapper.toDto(processDefinition);
    }

    @Override
    public WfProcessDefinitionDto create(WfProcessDefinition resources) {
        // 检查是否存在相同key的流程
        Optional<WfProcessDefinition> existing = processDefinitionRepository.findFirstByKeyAndLatestTrue(resources.getKey());
        if (existing.isPresent()) {
            // 版本号自增
            resources.setVersion(existing.get().getVersion() + 1);
        } else {
            resources.setVersion(1);
        }
        resources.setLatest(true);
        resources.setStatus(0); // 草稿状态
        
        // 更新旧版本为非最新
        existing.ifPresent(definition -> {
            definition.setLatest(false);
            processDefinitionRepository.save(definition);
        });
        
        return processDefinitionMapper.toDto(processDefinitionRepository.save(resources));
    }

    @Override
    public void update(WfProcessDefinition resources) {
        WfProcessDefinition processDefinition = processDefinitionRepository.findById(resources.getId()).orElseGet(WfProcessDefinition::new);
        ValidationUtil.isNull( processDefinition.getId(),"WfProcessDefinition","id",resources.getId());
        processDefinition.copy(resources);
        processDefinitionRepository.save(processDefinition);
    }

    @Override
    public void deleteAll(Long[] ids) {
        for (Long id : ids) {
            processDefinitionRepository.deleteById(id);
        }
    }

    @Override
    public void deploy(Long id) {
        WfProcessDefinition processDefinition = processDefinitionRepository.findById(id).orElseGet(WfProcessDefinition::new);
        ValidationUtil.isNull(processDefinition.getId(),"WfProcessDefinition","id",id);
        processDefinition.setStatus(1); // 激活状态
        processDefinition.setDeployTime(new Date());
        // TODO: 设置部署人
        processDefinitionRepository.save(processDefinition);
    }

    @Override
    public void activate(Long id) {
        WfProcessDefinition processDefinition = processDefinitionRepository.findById(id).orElseGet(WfProcessDefinition::new);
        ValidationUtil.isNull(processDefinition.getId(),"WfProcessDefinition","id",id);
        processDefinition.setStatus(1); // 激活状态
        processDefinitionRepository.save(processDefinition);
    }

    @Override
    public void suspend(Long id) {
        WfProcessDefinition processDefinition = processDefinitionRepository.findById(id).orElseGet(WfProcessDefinition::new);
        ValidationUtil.isNull(processDefinition.getId(),"WfProcessDefinition","id",id);
        processDefinition.setStatus(2); // 停用状态
        processDefinitionRepository.save(processDefinition);
    }

    @Override
    @Transactional(readOnly = true)
    public WfProcessDefinitionDto getLatestVersion(String key) {
        Optional<WfProcessDefinition> processDefinition = processDefinitionRepository.findFirstByKeyAndLatestTrue(key);
        return processDefinition.map(processDefinitionMapper::toDto).orElse(null);
    }

    @Override
    @Transactional(readOnly = true)
    public List<WfProcessDefinitionDto> getHistoryVersions(String key) {
        return processDefinitionMapper.toDto(processDefinitionRepository.findByKeyOrderByVersionDesc(key));
    }
}
