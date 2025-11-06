package me.zhengjie.modules.workflow.mapper;

import me.zhengjie.modules.workflow.domain.*;
import me.zhengjie.modules.workflow.service.dto.*;
import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;

import java.util.List;

/**
 * @author zhengjie
 * @date 2024-01-01
 */
@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface WorkflowMapper {

    WorkflowDefinition toEntity(WorkflowDefinitionDto dto);

    WorkflowDefinitionDto toDto(WorkflowDefinition entity);

    List<WorkflowDefinitionDto> toDto(List<WorkflowDefinition> entities);

    WorkflowNode toEntity(WorkflowNodeDto dto);

    WorkflowNodeDto toDto(WorkflowNode entity);

    List<WorkflowNodeDto> toDto(List<WorkflowNode> entities);

    NodePermission toEntity(NodePermissionDto dto);

    NodePermissionDto toDto(NodePermission entity);

    List<NodePermissionDto> toDto(List<NodePermission> entities);

    FormFieldPermission toEntity(FormFieldPermissionDto dto);

    FormFieldPermissionDto toDto(FormFieldPermission entity);

    List<FormFieldPermissionDto> toDto(List<FormFieldPermission> entities);

    WorkflowTransition toEntity(WorkflowTransitionDto dto);

    WorkflowTransitionDto toDto(WorkflowTransition entity);

    List<WorkflowTransitionDto> toDto(List<WorkflowTransition> entities);

    WorkflowInstance toEntity(WorkflowInstanceDto dto);

    WorkflowInstanceDto toDto(WorkflowInstance entity);

    List<WorkflowInstanceDto> toDto(List<WorkflowInstance> entities);

    WorkflowHistory toEntity(WorkflowHistoryDto dto);

    WorkflowHistoryDto toDto(WorkflowHistory entity);

    List<WorkflowHistoryDto> toDto(List<WorkflowHistory> entities);
}
