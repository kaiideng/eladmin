/*
 *  Copyright 2019-2025 Zheng Jie
 *
 *  Licensed under the Apache License, Version 2.0 (the "License");
 *  you may not use this file except in compliance with the License.
 *  You may obtain a copy of the License at
 *
 *  http://www.apache.org/licenses/LICENSE-2.0
 *
 *  Unless required by applicable law or agreed to in writing, software
 *  distributed under the License is distributed on an "AS IS" BASIS,
 *  WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 *  See the License for the specific language governing permissions and
 *  limitations under the License.
 */
package me.zhengjie.modules.workflow.service.dto;

import io.swagger.annotations.ApiModelProperty;
import lombok.Getter;
import lombok.Setter;
import me.zhengjie.base.BaseDTO;

import java.io.Serializable;
import java.util.Date;

/**
 * @author Zheng Jie
 * @date 2024-01-01
 */
@Getter
@Setter
public class WfProcessDefinitionDto extends BaseDTO implements Serializable {

    @ApiModelProperty(value = "ID")
    private Long id;

    @ApiModelProperty(value = "流程名称")
    private String name;

    @ApiModelProperty(value = "流程标识")
    private String key;

    @ApiModelProperty(value = "流程版本")
    private Integer version;

    @ApiModelProperty(value = "流程描述")
    private String description;

    @ApiModelProperty(value = "流程状态 (0:草稿, 1:激活, 2:停用)")
    private Integer status;

    @ApiModelProperty(value = "流程定义JSON")
    private String definitionJson;

    @ApiModelProperty(value = "表单ID")
    private Long formId;

    @ApiModelProperty(value = "表单配置")
    private String formConfig;

    @ApiModelProperty(value = "最新版本标识")
    private Boolean latest;

    @ApiModelProperty(value = "部署时间")
    private Date deployTime;

    @ApiModelProperty(value = "部署人")
    private String deployBy;
}
