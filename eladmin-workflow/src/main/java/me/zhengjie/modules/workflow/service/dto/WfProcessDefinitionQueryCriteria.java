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
import lombok.Data;
import me.zhengjie.annotation.Query;

import java.io.Serializable;
import java.util.Date;

/**
 * @author Zheng Jie
 * @date 2024-01-01
 */
@Data
public class WfProcessDefinitionQueryCriteria implements Serializable {

    @Query
    @ApiModelProperty(value = "ID")
    private Long id;

    @Query(blurry = "name,key,description")
    @ApiModelProperty(value = "模糊查询")
    private String blurry;

    @Query
    @ApiModelProperty(value = "流程标识")
    private String key;

    @Query
    @ApiModelProperty(value = "流程版本")
    private Integer version;

    @Query
    @ApiModelProperty(value = "流程状态 (0:草稿, 1:激活, 2:停用)")
    private Integer status;

    @Query
    @ApiModelProperty(value = "最新版本标识")
    private Boolean latest;

    @Query(type = Query.Type.BETWEEN)
    @ApiModelProperty(value = "创建时间")
    private List<Date> createTime;
}
