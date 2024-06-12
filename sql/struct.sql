SET FOREIGN_KEY_CHECKS = 0;

CREATE TABLE `dbz_schema_change` (
    `id` bigint NOT NULL AUTO_INCREMENT COMMENT '自增主键',
    `cluster_id` bigint DEFAULT NULL COMMENT '集群id',
    `schema_change_topic` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT 'kafka中schema的变更主题名称',
    `partition` int NOT NULL COMMENT '主题的分区',
    `offset` bigint NOT NULL COMMENT '记录的偏移量',
    `seq_no` int DEFAULT NULL COMMENT '序号',
    `key` varchar(1000) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT 'key',
    `value` text CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci COMMENT '值',
    `timestamp` bigint DEFAULT NULL COMMENT '时间戳',
    `connector` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '连接器',
    `table_id` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '表的id',
    `database_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '数据库名',
    `schema_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT 'schema名称',
    `table_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '表名称',
    `source_ts_ms` bigint DEFAULT NULL COMMENT '业务发生的时间',
    `ts_ms` bigint DEFAULT NULL COMMENT '同步到kafka主题里的时间',
    `type` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '表结构变化的类型',
    `ddl` text CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci COMMENT 'sql语句',
    `primary_keys` varchar(300) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '主键列表',
    `create_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '创建者',
    `create_time` datetime DEFAULT NULL COMMENT '创建时间',
    `update_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '更新者',
    `update_time` datetime DEFAULT NULL COMMENT '更新时间',
    PRIMARY KEY (`id`),
    UNIQUE KEY `dbz_schema_change_uniq` (`cluster_id`,`schema_change_topic`,`partition`,`offset`,`seq_no`) USING BTREE,
    CONSTRAINT `dbz_schema_change_cluster_fk` FOREIGN KEY (`cluster_id`) REFERENCES `dbz_cluster` (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci COMMENT='表结构跟踪表';

CREATE TABLE `dbz_schema_change_column` (
    `id` bigint NOT NULL AUTO_INCREMENT COMMENT '自增主键',
    `parent_id` bigint NOT NULL COMMENT '父表主键',
    `name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '列名称',
    `jdbc_type` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT 'jdbc类型',
    `native_type` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '本地名称',
    `type_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '类型名称',
    `type_expression` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '类型说明',
    `charset_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '字符集',
    `length` int DEFAULT NULL COMMENT '长度',
    `scale` int DEFAULT NULL COMMENT '精度',
    `position` int NOT NULL COMMENT '字段顺序',
    `optional` tinyint(1) NOT NULL COMMENT '是否可选',
    `auto_incremented` tinyint(1) NOT NULL COMMENT '是否自增',
    `generated` tinyint(1) DEFAULT NULL,
    `comment` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '注释',
    `default_value_expression` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '默认值',
    `enum_values` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '枚举',
    `key_seq` int DEFAULT NULL COMMENT '主键序号',
    `create_by` varchar(64) COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '创建者',
    `create_time` datetime DEFAULT NULL COMMENT '创建时间',
    `update_by` varchar(64) COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '更新者',
    `update_time` datetime DEFAULT NULL COMMENT '更新时间',
    PRIMARY KEY (`id`),
    KEY `parent_id` (`parent_id`),
    CONSTRAINT `dbz_schema_change_column_fk` FOREIGN KEY (`parent_id`) REFERENCES `dbz_schema_change` (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci COMMENT='表结构跟踪字段信息表';

SET FOREIGN_KEY_CHECKS = 1;


INSERT INTO `ry-vue`.`sys_menu` (`menu_name`, `parent_id`, `order_num`, `path`, `component`, `query`, `is_frame`, `is_cache`, `menu_type`, `visible`, `status`, `perms`, `icon`, `create_by`, `create_time`, `update_by`, `update_time`, `remark`)
VALUES ('数据结构', 0, 7, 'struct', NULL, NULL, 1, 0, 'M', '0', '0', NULL, 'dict', 'admin', sysdate(), '', NULL, '');
-- 按钮父菜单ID
SELECT @parentId0 := LAST_INSERT_ID();

-- 菜单 SQL
insert into `ry-vue`.`sys_menu` (menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark)
values('结构跟踪', @parentId0, '1', 'change', 'dbz/schema/change', 1, 0, 'C', '0', '0', 'dbz:change:list', 'eye-open', 'admin', sysdate(), '', null, '结构跟踪菜单');

-- 按钮父菜单ID
SELECT @parentId := LAST_INSERT_ID();

-- 按钮 SQL
insert into `ry-vue`.`sys_menu` (menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark)
values('结构跟踪查询', @parentId, '1',  '#', '', 1, 0, 'F', '0', '0', 'dbz:change:query',        '#', 'admin', sysdate(), '', null, '');

insert into `ry-vue`.`sys_menu` (menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark)
values('结构跟踪新增', @parentId, '2',  '#', '', 1, 0, 'F', '0', '0', 'dbz:change:add',          '#', 'admin', sysdate(), '', null, '');

insert into `ry-vue`.`sys_menu` (menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark)
values('结构跟踪修改', @parentId, '3',  '#', '', 1, 0, 'F', '0', '0', 'dbz:change:edit',         '#', 'admin', sysdate(), '', null, '');

insert into `ry-vue`.`sys_menu` (menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark)
values('结构跟踪删除', @parentId, '4',  '#', '', 1, 0, 'F', '0', '0', 'dbz:change:remove',       '#', 'admin', sysdate(), '', null, '');

insert into `ry-vue`.`sys_menu` (menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark)
values('结构跟踪导出', @parentId, '5',  '#', '', 1, 0, 'F', '0', '0', 'dbz:change:export',       '#', 'admin', sysdate(), '', null, '');

-- 菜单 SQL
insert into sys_menu (menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark)
values('结构跟踪字段', @parentId0, '1', 'column', 'dbz/schema/column', 1, 0, 'C', '1', '0', 'dbz:changeColumn:list', '#', 'admin', sysdate(), '', null, '结构跟踪字段信息菜单');

-- 按钮父菜单ID
SELECT @parentId := LAST_INSERT_ID();

-- 按钮 SQL
insert into sys_menu (menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark)
values('结构跟踪字段查询', @parentId, '1',  '#', '', 1, 0, 'F', '0', '0', 'dbz:changeColumn:query',        '#', 'admin', sysdate(), '', null, '');

insert into sys_menu (menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark)
values('结构跟踪字段新增', @parentId, '2',  '#', '', 1, 0, 'F', '0', '0', 'dbz:changeColumn:add',          '#', 'admin', sysdate(), '', null, '');

insert into sys_menu (menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark)
values('结构跟踪字段修改', @parentId, '3',  '#', '', 1, 0, 'F', '0', '0', 'dbz:changeColumn:edit',         '#', 'admin', sysdate(), '', null, '');

insert into sys_menu (menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark)
values('结构跟踪字段删除', @parentId, '4',  '#', '', 1, 0, 'F', '0', '0', 'dbz:changeColumn:remove',       '#', 'admin', sysdate(), '', null, '');

insert into sys_menu (menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark)
values('结构跟踪字段导出', @parentId, '5',  '#', '', 1, 0, 'F', '0', '0', 'dbz:changeColumn:export',       '#', 'admin', sysdate(), '', null, '');
