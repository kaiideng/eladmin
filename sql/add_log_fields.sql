-- 请手动执行以下SQL语句为sys_log表添加新字段
ALTER TABLE `sys_log` ADD `before_data` TEXT DEFAULT NULL COMMENT '操作前数据' AFTER `exception_detail`;
ALTER TABLE `sys_log` ADD `after_data` TEXT DEFAULT NULL COMMENT '操作后数据' AFTER `before_data`;
ALTER TABLE `sys_log` ADD `module` VARCHAR(255) DEFAULT NULL COMMENT '模块' AFTER `after_data`;
