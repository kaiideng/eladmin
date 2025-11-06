-- 工作流流程定义表
CREATE TABLE `wf_process_definition` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '流程ID',
  `name` varchar(255) NOT NULL COMMENT '流程名称',
  `key` varchar(255) NOT NULL COMMENT '流程标识',
  `version` int(11) NOT NULL COMMENT '流程版本',
  `description` varchar(500) DEFAULT NULL COMMENT '流程描述',
  `status` int(11) NOT NULL COMMENT '流程状态 (0:草稿, 1:激活, 2:停用)',
  `definition_json` longtext COMMENT '流程定义JSON',
  `form_id` bigint(20) DEFAULT NULL COMMENT '表单ID',
  `form_config` longtext COMMENT '表单配置',
  `latest` tinyint(1) NOT NULL COMMENT '最新版本标识',
  `deploy_time` datetime DEFAULT NULL COMMENT '部署时间',
  `deploy_by` varchar(255) DEFAULT NULL COMMENT '部署人',
  `create_by` varchar(255) DEFAULT NULL COMMENT '创建人',
  `update_by` varchar(255) DEFAULT NULL COMMENT '更新人',
  `create_time` datetime NOT NULL COMMENT '创建时间',
  `update_time` datetime NOT NULL COMMENT '更新时间',
  PRIMARY KEY (`id`),
  UNIQUE KEY `key_version` (`key`,`version`),
  KEY `idx_key_latest` (`key`,`latest`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='工作流流程定义表';

-- 工作流节点表
CREATE TABLE `wf_node` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '节点ID',
  `process_id` bigint(20) NOT NULL COMMENT '流程定义ID',
  `name` varchar(255) NOT NULL COMMENT '节点名称',
  `type` varchar(255) NOT NULL COMMENT '节点类型 (start:开始节点, task:任务节点, gateway:网关, end:结束节点)',
  `key` varchar(255) NOT NULL COMMENT '节点标识',
  `config` longtext COMMENT '节点配置JSON',
  `sort` int(11) DEFAULT NULL COMMENT '排序',
  `create_by` varchar(255) DEFAULT NULL COMMENT '创建人',
  `update_by` varchar(255) DEFAULT NULL COMMENT '更新人',
  `create_time` datetime NOT NULL COMMENT '创建时间',
  `update_time` datetime NOT NULL COMMENT '更新时间',
  PRIMARY KEY (`id`),
  KEY `idx_process_id` (`process_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='工作流节点表';

-- 工作流连线表
CREATE TABLE `wf_edge` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '连线ID',
  `process_id` bigint(20) NOT NULL COMMENT '流程定义ID',
  `source_node_id` bigint(20) NOT NULL COMMENT '源节点ID',
  `target_node_id` bigint(20) NOT NULL COMMENT '目标节点ID',
  `name` varchar(255) DEFAULT NULL COMMENT '连线名称',
  `condition` varchar(500) DEFAULT NULL COMMENT '条件表达式',
  `sort` int(11) DEFAULT NULL COMMENT '排序',
  `create_by` varchar(255) DEFAULT NULL COMMENT '创建人',
  `update_by` varchar(255) DEFAULT NULL COMMENT '更新人',
  `create_time` datetime NOT NULL COMMENT '创建时间',
  `update_time` datetime NOT NULL COMMENT '更新时间',
  PRIMARY KEY (`id`),
  KEY `idx_process_id` (`process_id`),
  KEY `idx_source_target` (`source_node_id`,`target_node_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='工作流连线表';

-- 工作流流程实例表
CREATE TABLE `wf_process_instance` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '实例ID',
  `process_id` bigint(20) NOT NULL COMMENT '流程定义ID',
  `version` int(11) NOT NULL COMMENT '流程定义版本',
  `name` varchar(255) NOT NULL COMMENT '实例名称',
  `business_key` varchar(255) DEFAULT NULL COMMENT '业务ID',
  `business_type` varchar(255) DEFAULT NULL COMMENT '业务类型',
  `status` varchar(255) NOT NULL COMMENT '状态 (running:运行中, completed:已完成, suspended:已挂起, terminated:已终止)',
  `start_by` varchar(255) NOT NULL COMMENT '发起人',
  `start_time` datetime NOT NULL COMMENT '发起时间',
  `end_time` datetime DEFAULT NULL COMMENT '结束时间',
  `current_node` varchar(255) DEFAULT NULL COMMENT '当前节点',
  `variables` longtext COMMENT '流程变量',
  `create_by` varchar(255) DEFAULT NULL COMMENT '创建人',
  `update_by` varchar(255) DEFAULT NULL COMMENT '更新人',
  `create_time` datetime NOT NULL COMMENT '创建时间',
  `update_time` datetime NOT NULL COMMENT '更新时间',
  PRIMARY KEY (`id`),
  KEY `idx_process_id` (`process_id`),
  KEY `idx_business_key` (`business_key`),
  KEY `idx_status` (`status`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='工作流流程实例表';

-- 工作流任务实例表
CREATE TABLE `wf_task_instance` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '任务ID',
  `instance_id` bigint(20) NOT NULL COMMENT '实例ID',
  `node_id` bigint(20) NOT NULL COMMENT '节点ID',
  `node_name` varchar(255) NOT NULL COMMENT '节点名称',
  `name` varchar(255) NOT NULL COMMENT '任务名称',
  `assignee` varchar(255) NOT NULL COMMENT '执行者',
  `status` varchar(255) NOT NULL COMMENT '状态 (pending:待处理, completed:已完成, rejected:已拒绝, canceled:已取消)',
  `start_time` datetime NOT NULL COMMENT '开始时间',
  `end_time` datetime DEFAULT NULL COMMENT '结束时间',
  `comment` varchar(500) DEFAULT NULL COMMENT '处理意见',
  `result` varchar(255) DEFAULT NULL COMMENT '处理结果',
  `variables` longtext COMMENT '任务变量',
  `create_by` varchar(255) DEFAULT NULL COMMENT '创建人',
  `update_by` varchar(255) DEFAULT NULL COMMENT '更新人',
  `create_time` datetime NOT NULL COMMENT '创建时间',
  `update_time` datetime NOT NULL COMMENT '更新时间',
  PRIMARY KEY (`id`),
  KEY `idx_instance_id` (`instance_id`),
  KEY `idx_node_id` (`node_id`),
  KEY `idx_assignee` (`assignee`),
  KEY `idx_status` (`status`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='工作流任务实例表';

-- 工作流表单关联表
CREATE TABLE `wf_form_relation` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT 'ID',
  `process_id` bigint(20) NOT NULL COMMENT '流程定义ID',
  `form_id` bigint(20) NOT NULL COMMENT '表单ID',
  `form_field` varchar(255) NOT NULL COMMENT '表单字段',
  `process_variable` varchar(255) NOT NULL COMMENT '流程变量',
  `type` varchar(255) NOT NULL COMMENT '关联类型 (input:输入, output:输出)',
  `create_by` varchar(255) DEFAULT NULL COMMENT '创建人',
  `update_by` varchar(255) DEFAULT NULL COMMENT '更新人',
  `create_time` datetime NOT NULL COMMENT '创建时间',
  `update_time` datetime NOT NULL COMMENT '更新时间',
  PRIMARY KEY (`id`),
  KEY `idx_process_id` (`process_id`),
  KEY `idx_form_id` (`form_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='工作流表单关联表';

-- 工作流权限绑定表
CREATE TABLE `wf_permission_bind` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT 'ID',
  `process_id` bigint(20) NOT NULL COMMENT '流程定义ID',
  `node_id` bigint(20) DEFAULT NULL COMMENT '节点ID',
  `permission_type` varchar(255) NOT NULL COMMENT '权限类型 (user:用户, role:角色, dept:部门)',
  `permission_value` varchar(255) NOT NULL COMMENT '权限值',
  `operation_type` varchar(255) NOT NULL COMMENT '操作类型 (view:查看, edit:编辑, approve:审批)',
  `create_by` varchar(255) DEFAULT NULL COMMENT '创建人',
  `update_by` varchar(255) DEFAULT NULL COMMENT '更新人',
  `create_time` datetime NOT NULL COMMENT '创建时间',
  `update_time` datetime NOT NULL COMMENT '更新时间',
  PRIMARY KEY (`id`),
  KEY `idx_process_id` (`process_id`),
  KEY `idx_node_id` (`node_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='工作流权限绑定表';
