CREATE TABLE `mc_system` (
     `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
     `system_code` varchar(20) COLLATE utf8mb4_general_ci NOT NULL COMMENT '系统代码',
     `system_name` varchar(50) COLLATE utf8mb4_general_ci NOT NULL COMMENT '系统名称',
     `launch_date` date DEFAULT NULL COMMENT '上线日期',
     `manufacturer` varchar(200) COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '厂商名称',
     `create_by` varchar(64) COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '创建者',
     `create_time` datetime DEFAULT NULL COMMENT '创建时间',
     `update_by` varchar(64) COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '更新者',
     `update_time` datetime DEFAULT NULL COMMENT '更新时间',
     PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci COMMENT='系统信息表';

CREATE TABLE `mc_database` (
    `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
    `system_id` bigint DEFAULT NULL COMMENT '系统id',
    `db_type` varchar(20) COLLATE utf8mb4_general_ci NOT NULL COMMENT '数据库类型',
    `ip_addr` varchar(20) COLLATE utf8mb4_general_ci NOT NULL COMMENT 'ip地址',
    `db_port` varchar(10) COLLATE utf8mb4_general_ci NOT NULL COMMENT '端口号',
    `jdbc_url` varchar(500) COLLATE utf8mb4_general_ci NOT NULL COMMENT 'jdbc连接url',
    `jdbc_driver` varchar(255) COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT 'jdbc驱动名称',
    `username` varchar(50) COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '数据库登录用户名',
    `password` varchar(50) COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '数据库登录密码',
    `create_by` varchar(64) COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '创建者',
    `create_time` datetime DEFAULT NULL COMMENT '创建时间',
    `update_by` varchar(64) COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '更新者',
    `update_time` datetime DEFAULT NULL COMMENT '更新时间',
    PRIMARY KEY (`id`),
    KEY `FK_SYSTEM` (`system_id`),
    CONSTRAINT `FK_SYSTEM` FOREIGN KEY (`system_id`) REFERENCES `mc_system` (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci COMMENT='数据库连接信息表';


-- 菜单 SQL
insert into sys_menu (menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark)
values('系统信息', '2044', '1', 'dbz', 'dbz/connections/system', 1, 0, 'C', '0', '0', 'dbz:system:list', '#', 'admin', sysdate(), '', null, '系统信息菜单');

-- 按钮父菜单ID
SELECT @parentId := LAST_INSERT_ID();

-- 按钮 SQL
insert into sys_menu (menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark)
values('系统信息查询', @parentId, '1',  '#', '', 1, 0, 'F', '0', '0', 'dbz:system:query',        '#', 'admin', sysdate(), '', null, '');

insert into sys_menu (menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark)
values('系统信息新增', @parentId, '2',  '#', '', 1, 0, 'F', '0', '0', 'dbz:system:add',          '#', 'admin', sysdate(), '', null, '');

insert into sys_menu (menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark)
values('系统信息修改', @parentId, '3',  '#', '', 1, 0, 'F', '0', '0', 'dbz:system:edit',         '#', 'admin', sysdate(), '', null, '');

insert into sys_menu (menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark)
values('系统信息删除', @parentId, '4',  '#', '', 1, 0, 'F', '0', '0', 'dbz:system:remove',       '#', 'admin', sysdate(), '', null, '');

insert into sys_menu (menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark)
values('系统信息导出', @parentId, '5',  '#', '', 1, 0, 'F', '0', '0', 'dbz:system:export',       '#', 'admin', sysdate(), '', null, '');


-- 菜单 SQL
insert into sys_menu (menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark)
values('数据库连接信息', '3', '1', 'database', 'system/database/index', 1, 0, 'C', '0', '0', 'system:database:list', '#', 'admin', sysdate(), '', null, '数据库连接信息菜单');

-- 按钮父菜单ID
SELECT @parentId := LAST_INSERT_ID();

-- 按钮 SQL
insert into sys_menu (menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark)
values('数据库连接信息查询', @parentId, '1',  '#', '', 1, 0, 'F', '0', '0', 'system:database:query',        '#', 'admin', sysdate(), '', null, '');

insert into sys_menu (menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark)
values('数据库连接信息新增', @parentId, '2',  '#', '', 1, 0, 'F', '0', '0', 'system:database:add',          '#', 'admin', sysdate(), '', null, '');

insert into sys_menu (menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark)
values('数据库连接信息修改', @parentId, '3',  '#', '', 1, 0, 'F', '0', '0', 'system:database:edit',         '#', 'admin', sysdate(), '', null, '');

insert into sys_menu (menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark)
values('数据库连接信息删除', @parentId, '4',  '#', '', 1, 0, 'F', '0', '0', 'system:database:remove',       '#', 'admin', sysdate(), '', null, '');

insert into sys_menu (menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark)
values('数据库连接信息导出', @parentId, '5',  '#', '', 1, 0, 'F', '0', '0', 'system:database:export',       '#', 'admin', sysdate(), '', null, '');
