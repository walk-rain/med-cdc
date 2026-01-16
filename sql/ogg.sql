/*
 Navicat Premium Data Transfer

 Source Server         : LOCAL
 Source Server Type    : MySQL
 Source Server Version : 80034
 Source Host           : localhost:3306
 Source Schema         : ry-vue

 Target Server Type    : MySQL
 Target Server Version : 80034
 File Encoding         : 65001

 Date: 07/04/2024 14:33:10
*/

SET NAMES utf8mb4;
SET FOREIGN_KEY_CHECKS = 0;

-- ----------------------------
-- Table structure for ogg_sync_info
-- ----------------------------
CREATE TABLE `ogg_sync_info`  (
    `id` int NOT NULL AUTO_INCREMENT COMMENT '主键',
    `sync_type` enum('源端','目标端') CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '类型',
    `server_type` enum('windows','linux') CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '操作系统类型',
    `system_id` bigint NOT NULL COMMENT '系统id',
    `server_ip` varchar(15) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '服务器ip',
    `ogg_manager_port` int NULL DEFAULT NULL COMMENT 'ogg的manager端口',
    `ogg_install_dir` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT 'ogg的安装目录',
    `database_id` bigint NOT NULL COMMENT '数据库id',
    `checkpoint_table_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '检查点表名',
    `create_by` varchar(64) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NULL DEFAULT '' COMMENT '创建者',
    `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
    `update_by` varchar(64) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NULL DEFAULT '' COMMENT '更新者',
    `update_time` datetime NULL DEFAULT NULL COMMENT '更新时间',
    PRIMARY KEY (`id`) USING BTREE,
    INDEX `system_id`(`system_id` ASC) USING BTREE,
    INDEX `database_id`(`database_id` ASC) USING BTREE,
    CONSTRAINT `ogg_sync_info_ibfk_1` FOREIGN KEY (`system_id`) REFERENCES `mc_system` (`id`) ON DELETE RESTRICT ON UPDATE RESTRICT,
    CONSTRAINT `ogg_sync_info_ibfk_2` FOREIGN KEY (`database_id`) REFERENCES `mc_database` (`id`) ON DELETE RESTRICT ON UPDATE RESTRICT
) ENGINE = InnoDB AUTO_INCREMENT = 3 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = 'ogg部署信息表';

-- ----------------------------
-- Table structure for ogg_sync_process
-- ----------------------------
CREATE TABLE `ogg_sync_process`  (
    `id` int NOT NULL AUTO_INCREMENT COMMENT '主键',
    `process_name` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '进程名称',
    `biz_desc` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL COMMENT '业务名称',
    `process_type` enum('未知','抽取','投递','复制') CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '进程类型',
    `process_status` enum('UNKNOWN','RUNNING','STOPPED','ABENDED') CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '进程状态',
    `audit_time` datetime NULL DEFAULT NULL COMMENT '审计时间',
    `last_sync_time` datetime NULL DEFAULT NULL COMMENT '上次同步时间',
    `ogg_sync_info_id` int NOT NULL COMMENT '部署信息id',
    `create_by` varchar(64) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NULL DEFAULT '' COMMENT '创建者',
    `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
    `update_by` varchar(64) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NULL DEFAULT '' COMMENT '更新者',
    `update_time` datetime NULL DEFAULT NULL COMMENT '更新时间',
    PRIMARY KEY (`id`) USING BTREE,
    UNIQUE INDEX `ogg_sync_process_idx`(`process_name` ASC, `ogg_sync_info_id` ASC) USING BTREE,
    INDEX `ogg_sync_info_id`(`ogg_sync_info_id` ASC) USING BTREE,
    CONSTRAINT `ogg_sync_process_ibfk_1` FOREIGN KEY (`ogg_sync_info_id`) REFERENCES `ogg_sync_info` (`id`) ON DELETE RESTRICT ON UPDATE RESTRICT
) ENGINE = InnoDB AUTO_INCREMENT = 6 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = 'ogg同步进程表';

SET FOREIGN_KEY_CHECKS = 1;


insert into sys_menu (menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark)
values('数据采集【OGG】', 0, 8, 'ogg', NULL, 1, 0, 'M', '0', '0', NULL, 'exit-fullscreen', 'admin', sysdate(), '', null, '');

SELECT @parentId0 := LAST_INSERT_ID();

-- 菜单 SQL
insert into sys_menu (menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark)
values('部署信息', @parentId0, '1', 'info', 'ogg/info/index', 1, 0, 'C', '0', '0', 'ogg:info:list', 'component', 'admin', sysdate(), '', null, 'ogg部署信息菜单');

-- 按钮父菜单ID
SELECT @parentId := LAST_INSERT_ID();

-- 按钮 SQL
insert into sys_menu (menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark)
values('ogg部署信息查询', @parentId, '1',  '#', '', 1, 0, 'F', '0', '0', 'ogg:info:query',        '#', 'admin', sysdate(), '', null, '');

insert into sys_menu (menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark)
values('ogg部署信息新增', @parentId, '2',  '#', '', 1, 0, 'F', '0', '0', 'ogg:info:add',          '#', 'admin', sysdate(), '', null, '');

insert into sys_menu (menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark)
values('ogg部署信息修改', @parentId, '3',  '#', '', 1, 0, 'F', '0', '0', 'ogg:info:edit',         '#', 'admin', sysdate(), '', null, '');

insert into sys_menu (menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark)
values('ogg部署信息删除', @parentId, '4',  '#', '', 1, 0, 'F', '0', '0', 'ogg:info:remove',       '#', 'admin', sysdate(), '', null, '');

insert into sys_menu (menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark)
values('ogg部署信息导出', @parentId, '5',  '#', '', 1, 0, 'F', '0', '0', 'ogg:info:export',       '#', 'admin', sysdate(), '', null, '');


-- 菜单 SQL
insert into sys_menu (menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark)
values('同步进程', @parentId0, '2', 'process', 'ogg/process/index', 1, 0, 'C', '0', '0', 'ogg:process:list', 'row', 'admin', sysdate(), '', null, 'ogg同步进程菜单');

-- 按钮父菜单ID
SELECT @parentId := LAST_INSERT_ID();

-- 按钮 SQL
insert into sys_menu (menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark)
values('ogg同步进程查询', @parentId, '1',  '#', '', 1, 0, 'F', '0', '0', 'ogg:process:query',        '#', 'admin', sysdate(), '', null, '');

insert into sys_menu (menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark)
values('ogg同步进程新增', @parentId, '2',  '#', '', 1, 0, 'F', '0', '0', 'ogg:process:add',          '#', 'admin', sysdate(), '', null, '');

insert into sys_menu (menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark)
values('ogg同步进程修改', @parentId, '3',  '#', '', 1, 0, 'F', '0', '0', 'ogg:process:edit',         '#', 'admin', sysdate(), '', null, '');

insert into sys_menu (menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark)
values('ogg同步进程删除', @parentId, '4',  '#', '', 1, 0, 'F', '0', '0', 'ogg:process:remove',       '#', 'admin', sysdate(), '', null, '');

insert into sys_menu (menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark)
values('ogg同步进程导出', @parentId, '5',  '#', '', 1, 0, 'F', '0', '0', 'ogg:process:export',       '#', 'admin', sysdate(), '', null, '');