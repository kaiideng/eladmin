package me.zhengjie.modules.workflow.rest;

import me.zhengjie.aop.log.Log;
import me.zhengjie.modules.workflow.domain.WfProcessDefinition;
import me.zhengjie.modules.workflow.service.WfProcessDefinitionService;
import me.zhengjie.modules.workflow.service.dto.WfProcessDefinitionDto;
import me.zhengjie.modules.workflow.service.dto.WfProcessDefinitionQueryCriteria;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import me.zhengjie.annotation.Log;

import java.util.Map;
import java.util.List;

/**
 * @author zhengjie
 * @date 2024-01-01
 */
@Api(tags = "工作流:流程定义管理")
@RestController
@RequestMapping("/api/wfProcessDefinition")
public class WfProcessDefinitionController {

    private final WfProcessDefinitionService processDefinitionService;

    public WfProcessDefinitionController(WfProcessDefinitionService processDefinitionService) {
        this.processDefinitionService = processDefinitionService;
    }

    @Log("查询流程定义")
    @ApiOperation("查询流程定义")
    @GetMapping
    @PreAuthorize("@el.check('wfProcessDefinition:list')")
    public ResponseEntity<Object> query(WfProcessDefinitionQueryCriteria criteria, Pageable pageable) {
        Map<String, Object> map = processDefinitionService.queryAll(criteria, pageable);
        return new ResponseEntity<>(map,HttpStatus.OK);
    }

    @Log("查询所有流程定义")
    @ApiOperation("查询所有流程定义")
    @GetMapping(value = "/all")
    @PreAuthorize("@el.check('wfProcessDefinition:list')")
    public ResponseEntity<Object> queryAll(WfProcessDefinitionQueryCriteria criteria) {
        List<WfProcessDefinitionDto> list = processDefinitionService.queryAll(criteria);
        return new ResponseEntity<>(list,HttpStatus.OK);
    }

    @Log("创建流程定义")
    @ApiOperation("创建流程定义")
    @PostMapping
    @PreAuthorize("@el.check('wfProcessDefinition:add')")
    public ResponseEntity<Object> create(@Validated @RequestBody WfProcessDefinition resources) {
        return new ResponseEntity<>(processDefinitionService.create(resources),HttpStatus.CREATED);
    }

    @Log("修改流程定义")
    @ApiOperation("修改流程定义")
    @PutMapping
    @PreAuthorize("@el.check('wfProcessDefinition:edit')")
    public ResponseEntity<Object> update(@Validated @RequestBody WfProcessDefinition resources) {
        processDefinitionService.update(resources);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

    @Log("删除流程定义")
    @ApiOperation("删除流程定义")
    @DeleteMapping
    @PreAuthorize("@el.check('wfProcessDefinition:del')")
    public ResponseEntity<Object> deleteAll(@RequestBody Long[] ids) {
        processDefinitionService.deleteAll(ids);
        return new ResponseEntity<>(HttpStatus.OK);
    }

    @Log("部署流程")
    @ApiOperation("部署流程")
    @PostMapping(value = "/deploy/{id}")
    @PreAuthorize("@el.check('wfProcessDefinition:deploy')")
    public ResponseEntity<Object> deploy(@PathVariable Long id) {
        processDefinitionService.deploy(id);
        return new ResponseEntity<>(HttpStatus.OK);
    }

    @Log("激活流程")
    @ApiOperation("激活流程")
    @PostMapping(value = "/activate/{id}")
    @PreAuthorize("@el.check('wfProcessDefinition:activate')")
    public ResponseEntity<Object> activate(@PathVariable Long id) {
        processDefinitionService.activate(id);
        return new ResponseEntity<>(HttpStatus.OK);
    }

    @Log("停用流程")
    @ApiOperation("停用流程")
    @PostMapping(value = "/suspend/{id}")
    @PreAuthorize("@el.check('wfProcessDefinition:suspend')")
    public ResponseEntity<Object> suspend(@PathVariable Long id) {
        processDefinitionService.suspend(id);
        return new ResponseEntity<>(HttpStatus.OK);
    }

    @Log("获取最新版本")
    @ApiOperation("获取最新版本")
    @GetMapping(value = "/latest/{key}")
    @PreAuthorize("@el.check('wfProcessDefinition:list')")
    public ResponseEntity<Object> getLatestVersion(@PathVariable String key) {
        return new ResponseEntity<>(processDefinitionService.getLatestVersion(key),HttpStatus.OK);
    }

    @Log("获取历史版本")
    @ApiOperation("获取历史版本")
    @GetMapping(value = "/history/{key}")
    @PreAuthorize("@el.check('wfProcessDefinition:list')")
    public ResponseEntity<Object> getHistoryVersions(@PathVariable String key) {
        return new ResponseEntity<>(processDefinitionService.getHistoryVersions(key),HttpStatus.OK);
    }
}
