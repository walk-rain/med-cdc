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

 Date: 17/11/2023 12:25:36
*/

SET NAMES utf8mb4;
SET FOREIGN_KEY_CHECKS = 0;

-- ----------------------------
-- Table structure for dbz_cluster
-- ----------------------------
DROP TABLE IF EXISTS `dbz_cluster`;
CREATE TABLE `dbz_cluster`  (
    `id` bigint NOT NULL AUTO_INCREMENT COMMENT 'id',
    `cluster_name` varchar(50) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NULL DEFAULT '' COMMENT '集群名称',
    `zk_host` varchar(50) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NULL DEFAULT '' COMMENT 'zookeeper主机名',
    `zk_port` varchar(50) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NULL DEFAULT '' COMMENT 'zookeeper端口',
    `bootstrap_servers` varchar(50) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NULL DEFAULT '' COMMENT 'kafka连接',
    `connect_servers` varchar(50) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NULL DEFAULT '' COMMENT 'kafaka connect连接',
    `create_by` varchar(64) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NULL DEFAULT '' COMMENT '创建者',
    `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
    `update_by` varchar(64) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NULL DEFAULT '' COMMENT '更新者',
    `update_time` datetime NULL DEFAULT NULL COMMENT '更新时间',
    PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb3 COLLATE = utf8mb3_general_ci COMMENT = '集群配置表';

-- ----------------------------
-- Table structure for dbz_connectors
-- ----------------------------
DROP TABLE IF EXISTS `dbz_connectors`;
CREATE TABLE `dbz_connectors`  (
    `id` bigint NOT NULL AUTO_INCREMENT COMMENT 'id',
    `cluster_id` bigint NOT NULL,
    `name` varchar(50) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NULL DEFAULT '' COMMENT '名称',
    `system_id` bigint NULL DEFAULT NULL COMMENT '所属系统',
    `state` varchar(20) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NULL DEFAULT NULL COMMENT '运行状态',
    `type` varchar(10) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NULL DEFAULT NULL COMMENT '同步类型',
    `key` varchar(255) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NULL DEFAULT NULL COMMENT 'key',
    `config` varchar(3000) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NULL DEFAULT NULL COMMENT 'connector配置',
    `topic` varchar(255) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NULL DEFAULT NULL COMMENT 'topic名称',
    `task_num` int DEFAULT NULL COMMENT 'task数量',
    `schema_history_topic` varchar(255) DEFAULT NULL COMMENT 'schema历史主题',
    `schema_change_topic` varchar(255) DEFAULT NULL COMMENT 'schema变更主题',
    `create_by` varchar(64) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NULL DEFAULT '' COMMENT '创建者',
    `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
    `update_by` varchar(64) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NULL DEFAULT '' COMMENT '更新者',
    `update_time` datetime NULL DEFAULT NULL COMMENT '更新时间',
    PRIMARY KEY (`id`) USING BTREE,
    INDEX `dbz_connectors_cluster_fk`(`cluster_id` ASC) USING BTREE,
    INDEX `dbz_connectors_system_fk`(`system_id` ASC) USING BTREE,
    UNIQUE INDEX `dbz_connectors_uniq`(`cluster_id` ASC, `name` ASC) USING BTREE,
    CONSTRAINT `dbz_connectors_cluster_fk` FOREIGN KEY (`cluster_id`) REFERENCES `dbz_cluster` (`id`) ON DELETE RESTRICT ON UPDATE RESTRICT,
    CONSTRAINT `dbz_connectors_system_fk` FOREIGN KEY (`system_id`) REFERENCES `mc_system` (`id`) ON DELETE RESTRICT ON UPDATE RESTRICT
) ENGINE = InnoDB CHARACTER SET = utf8mb3 COLLATE = utf8mb3_general_ci COMMENT = '同步进程表';

-- ----------------------------
-- Table structure for dbz_plugin
-- ----------------------------
DROP TABLE IF EXISTS `dbz_plugin`;
CREATE TABLE `dbz_plugin` (
    `id` bigint NOT NULL AUTO_INCREMENT COMMENT 'id',
    `class_name` varchar(300) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci DEFAULT '' COMMENT '类名',
    `type` varchar(50) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci DEFAULT NULL COMMENT '类型',
    `version` varchar(50) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci DEFAULT '' COMMENT '版本',
    `cluster_id` bigint NOT NULL COMMENT '集群id',
    `create_by` varchar(64) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci DEFAULT '' COMMENT '创建者',
    `create_time` datetime DEFAULT NULL COMMENT '创建时间',
    `update_by` varchar(64) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci DEFAULT '' COMMENT '更新者',
    `update_time` datetime DEFAULT NULL COMMENT '更新时间',
    PRIMARY KEY (`id`) USING BTREE,
    UNIQUE KEY `dbz_plugin_uniq` (`cluster_id`,`class_name`,`type`),
    CONSTRAINT `dbz_plugin_cluster_FK` FOREIGN KEY (`cluster_id`) REFERENCES `dbz_cluster` (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci COMMENT='同步插件表';

-- ----------------------------
-- Table structure for dbz_property
-- ----------------------------
DROP TABLE IF EXISTS `dbz_plugin_config`;
CREATE TABLE `dbz_plugin_config` (
    `id` bigint NOT NULL AUTO_INCREMENT COMMENT 'id',
    `pid` bigint NOT NULL COMMENT '插件id',
    `name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '名称',
    `type` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '类型',
    `required` tinyint(1) DEFAULT '0' COMMENT '是否必需',
    `default_value` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '默认值',
    `importance` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '重要性',
    `documentation` text CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci COMMENT '文档说明',
    `group_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '分组名称',
    `width` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '宽度',
    `display_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '显示名称',
    `dependents` text CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci COMMENT '依赖关系',
    `order_num` int NOT NULL COMMENT '排序',
    `create_by` varchar(64) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci DEFAULT '' COMMENT '创建者',
    `create_time` datetime DEFAULT NULL COMMENT '创建时间',
    `update_by` varchar(64) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci DEFAULT '' COMMENT '更新者',
    `update_time` datetime DEFAULT NULL COMMENT '更新时间',
    PRIMARY KEY (`id`) USING BTREE,
    UNIQUE KEY `dbz_plugin_config_uniq` (`pid`,`name`),
    CONSTRAINT `dbz_plugin_config_FK` FOREIGN KEY (`pid`) REFERENCES `dbz_plugin` (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci COMMENT='同步配置表';

-- ----------------------------
-- Table structure for mc_database
-- ----------------------------
DROP TABLE IF EXISTS `mc_database`;
CREATE TABLE `mc_database`  (
    `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
    `system_id` bigint NULL DEFAULT NULL COMMENT '系统id',
    `db_type` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '数据库类型',
    `ip_addr` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT 'ip地址',
    `db_port` varchar(10) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '端口号',
    `jdbc_url` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT 'jdbc连接url',
    `jdbc_driver` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT 'jdbc驱动名称',
    `username` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '数据库登录用户名',
    `password` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '数据库登录密码',
    `create_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '创建者',
    `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
    `update_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '更新者',
    `update_time` datetime NULL DEFAULT NULL COMMENT '更新时间',
    `name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '名称',
    PRIMARY KEY (`id`) USING BTREE,
    UNIQUE INDEX `idx_name`(`name` ASC) USING BTREE,
    INDEX `FK_SYSTEM`(`system_id` ASC) USING BTREE,
    CONSTRAINT `FK_SYSTEM` FOREIGN KEY (`system_id`) REFERENCES `mc_system` (`id`) ON DELETE RESTRICT ON UPDATE RESTRICT
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '数据库连接信息表';

-- ----------------------------
-- Table structure for mc_system
-- ----------------------------
DROP TABLE IF EXISTS `mc_system`;
CREATE TABLE `mc_system`  (
    `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
    `system_code` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '系统代码',
    `system_name` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '系统名称',
    `launch_date` date NULL DEFAULT NULL COMMENT '上线日期',
    `manufacturer` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '厂商名称',
    `create_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '创建者',
    `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
    `update_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '更新者',
    `update_time` datetime NULL DEFAULT NULL COMMENT '更新时间',
    PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '系统信息表';

SET FOREIGN_KEY_CHECKS = 1;

CREATE TABLE `dbz_schema_change` (
    `id` bigint NOT NULL AUTO_INCREMENT COMMENT '自增主键',
    `schema_change_topic` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT 'kafka中schema的变更主题名称',
    `partition` int NOT NULL COMMENT '主题的分区',
    `offset` bigint NOT NULL COMMENT '记录的偏移量',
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
    UNIQUE KEY `dbz_schema_change_uniq` (`schema_change_topic`,`partition`,`offset`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci COMMENT='表结构跟踪表';


-- 菜单 SQL
INSERT INTO `ry-vue`.`sys_menu` (`menu_name`, `parent_id`, `order_num`, `path`, `component`, `query`, `is_frame`, `is_cache`, `menu_type`, `visible`, `status`, `perms`, `icon`, `create_by`, `create_time`, `update_by`, `update_time`, `remark`)
VALUES ('连接管理', 0, 5, 'mc', NULL, NULL, 1, 0, 'M', '0', '0', NULL, 'link', 'admin', sysdate(), '', NULL, '');
-- 按钮父菜单ID
SELECT @parentId0 := LAST_INSERT_ID();

insert into `ry-vue`.`sys_menu` (menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark)
values('系统信息', @parentId0, 1, 'dbz', 'dbz/connections/system', 1, 0, 'C', '0', '0', 'dbz:system:list', 'code', 'admin', sysdate(), '', null, '系统信息菜单');
SELECT @parentId := LAST_INSERT_ID();
insert into `ry-vue`.`sys_menu` (menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark)
values('系统信息查询', @parentId, 1,  '#', '', 1, 0, 'F', '0', '0', 'dbz:system:query',        '#', 'admin', sysdate(), '', null, '');

insert into `ry-vue`.`sys_menu` (menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark)
values('系统信息新增', @parentId, 2,  '#', '', 1, 0, 'F', '0', '0', 'dbz:system:add',          '#', 'admin', sysdate(), '', null, '');

insert into `ry-vue`.`sys_menu` (menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark)
values('系统信息修改', @parentId, 3,  '#', '', 1, 0, 'F', '0', '0', 'dbz:system:edit',         '#', 'admin', sysdate(), '', null, '');

insert into `ry-vue`.`sys_menu` (menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark)
values('系统信息删除', @parentId, 4,  '#', '', 1, 0, 'F', '0', '0', 'dbz:system:remove',       '#', 'admin', sysdate(), '', null, '');

insert into `ry-vue`.`sys_menu` (menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark)
values('系统信息导出', @parentId, 5,  '#', '', 1, 0, 'F', '0', '0', 'dbz:system:export',       '#', 'admin', sysdate(), '', null, '');


-- 菜单 SQL
insert into `ry-vue`.`sys_menu` (menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark)
values('数据库连接', @parentId0, 2, 'database', 'dbz/connections/database', 1, 0, 'C', '0', '0', 'dbz:database:list', 'list', 'admin', sysdate(), '', null, '数据库连接菜单');
SELECT @parentId := LAST_INSERT_ID();
insert into `ry-vue`.`sys_menu` (menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark)
values('数据库连接查询', @parentId, 1,  '#', '', 1, 0, 'F', '0', '0', 'dbz:database:query',        '#', 'admin', sysdate(), '', null, '');

insert into `ry-vue`.`sys_menu` (menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark)
values('数据库连接新增', @parentId, 2,  '#', '', 1, 0, 'F', '0', '0', 'dbz:database:add',          '#', 'admin', sysdate(), '', null, '');

insert into `ry-vue`.`sys_menu` (menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark)
values('数据库连接修改', @parentId, 3,  '#', '', 1, 0, 'F', '0', '0', 'dbz:database:edit',         '#', 'admin', sysdate(), '', null, '');

insert into `ry-vue`.`sys_menu` (menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark)
values('数据库连接删除', @parentId, 4,  '#', '', 1, 0, 'F', '0', '0', 'dbz:database:remove',       '#', 'admin', sysdate(), '', null, '');

insert into `ry-vue`.`sys_menu` (menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark)
values('数据库连接导出', @parentId, 5,  '#', '', 1, 0, 'F', '0', '0', 'dbz:database:export',       '#', 'admin', sysdate(), '', null, '');


-- 菜单 SQL
INSERT INTO `ry-vue`.`sys_menu` (`menu_name`, `parent_id`, `order_num`, `path`, `component`, `query`, `is_frame`, `is_cache`, `menu_type`, `visible`, `status`, `perms`, `icon`, `create_by`, `create_time`, `update_by`, `update_time`, `remark`)
VALUES ('数据采集', 0, 6, 'dbz', NULL, NULL, 1, 0, 'M', '0', '0', NULL, 'example', 'admin', '2023-08-09 21:53:17', '', NULL, '');
-- 按钮父菜单ID
SELECT @parentId0 := LAST_INSERT_ID();

-- ------------
-- 1. 插件管理
-- ------------
INSERT INTO `ry-vue`.`sys_menu` (`menu_name`, `parent_id`, `order_num`, `path`, `component`, `query`, `is_frame`, `is_cache`, `menu_type`, `visible`, `status`, `perms`, `icon`, `create_by`, `create_time`, `update_by`, `update_time`, `remark`)
VALUES ('插件管理', @parentId0, 1, 'plugin', 'dbz/plugin/index', NULL, 1, 0, 'C', '0', '0', 'dbz:plugin:list', 'build', 'admin', sysdate(), 'admin', sysdate(), '同步插件菜单');
SELECT @parentId := LAST_INSERT_ID();
INSERT INTO `ry-vue`.`sys_menu` (`menu_name`, `parent_id`, `order_num`, `path`, `component`, `query`, `is_frame`, `is_cache`, `menu_type`, `visible`, `status`, `perms`, `icon`, `create_by`, `create_time`, `update_by`, `update_time`, `remark`)
VALUES ('同步插件查询', @parentId, 1, '#', '', NULL, 1, 0, 'F', '0', '0', 'dbz:plugin:query', '#', 'admin', sysdate(), '', NULL, '');
INSERT INTO `ry-vue`.`sys_menu` (`menu_name`, `parent_id`, `order_num`, `path`, `component`, `query`, `is_frame`, `is_cache`, `menu_type`, `visible`, `status`, `perms`, `icon`, `create_by`, `create_time`, `update_by`, `update_time`, `remark`)
VALUES ('同步插件新增', @parentId, 2, '#', '', NULL, 1, 0, 'F', '0', '0', 'dbz:plugin:add', '#', 'admin', sysdate(), '', NULL, '');
INSERT INTO `ry-vue`.`sys_menu` (`menu_name`, `parent_id`, `order_num`, `path`, `component`, `query`, `is_frame`, `is_cache`, `menu_type`, `visible`, `status`, `perms`, `icon`, `create_by`, `create_time`, `update_by`, `update_time`, `remark`)
VALUES ('同步插件修改', @parentId, 3, '#', '', NULL, 1, 0, 'F', '0', '0', 'dbz:plugin:edit', '#', 'admin', sysdate(), '', NULL, '');
INSERT INTO `ry-vue`.`sys_menu` (`menu_name`, `parent_id`, `order_num`, `path`, `component`, `query`, `is_frame`, `is_cache`, `menu_type`, `visible`, `status`, `perms`, `icon`, `create_by`, `create_time`, `update_by`, `update_time`, `remark`)
VALUES ('同步插件删除', @parentId, 4, '#', '', NULL, 1, 0, 'F', '0', '0', 'dbz:plugin:remove', '#', 'admin', sysdate(), '', NULL, '');
INSERT INTO `ry-vue`.`sys_menu` (`menu_name`, `parent_id`, `order_num`, `path`, `component`, `query`, `is_frame`, `is_cache`, `menu_type`, `visible`, `status`, `perms`, `icon`, `create_by`, `create_time`, `update_by`, `update_time`, `remark`)
VALUES ('同步插件导出', @parentId, 5, '#', '', NULL, 1, 0, 'F', '0', '0', 'dbz:plugin:export', '#', 'admin', sysdate(), '', NULL, '');

-- ------------
-- 2. 集群配置
-- ------------
INSERT INTO `ry-vue`.`sys_menu` (`menu_name`, `parent_id`, `order_num`, `path`, `component`, `query`, `is_frame`, `is_cache`, `menu_type`, `visible`, `status`, `perms`, `icon`, `create_by`, `create_time`, `update_by`, `update_time`, `remark`)
VALUES ('集群配置', @parentId0, 2, 'cluster', 'dbz/cluster/index', NULL, 1, 0, 'C', '0', '0', 'dbz:cluster:list', 'druid', 'admin', sysdate(), 'admin', sysdate(), '集群配置菜单');
SELECT @parentId := LAST_INSERT_ID();
INSERT INTO `ry-vue`.`sys_menu` (`menu_name`, `parent_id`, `order_num`, `path`, `component`, `query`, `is_frame`, `is_cache`, `menu_type`, `visible`, `status`, `perms`, `icon`, `create_by`, `create_time`, `update_by`, `update_time`, `remark`)
VALUES ('集群配置查询', @parentId, 1, '#', '', NULL, 1, 0, 'F', '0', '0', 'dbz:cluster:query', '#', 'admin', sysdate(), '', NULL, '');
INSERT INTO `ry-vue`.`sys_menu` (`menu_name`, `parent_id`, `order_num`, `path`, `component`, `query`, `is_frame`, `is_cache`, `menu_type`, `visible`, `status`, `perms`, `icon`, `create_by`, `create_time`, `update_by`, `update_time`, `remark`)
VALUES ('集群配置新增', @parentId, 2, '#', '', NULL, 1, 0, 'F', '0', '0', 'dbz:cluster:add', '#', 'admin', sysdate(), '', NULL, '');
INSERT INTO `ry-vue`.`sys_menu` (`menu_name`, `parent_id`, `order_num`, `path`, `component`, `query`, `is_frame`, `is_cache`, `menu_type`, `visible`, `status`, `perms`, `icon`, `create_by`, `create_time`, `update_by`, `update_time`, `remark`)
VALUES ('集群配置修改', @parentId, 3, '#', '', NULL, 1, 0, 'F', '0', '0', 'dbz:cluster:edit', '#', 'admin', sysdate(), '', NULL, '');
INSERT INTO `ry-vue`.`sys_menu` (`menu_name`, `parent_id`, `order_num`, `path`, `component`, `query`, `is_frame`, `is_cache`, `menu_type`, `visible`, `status`, `perms`, `icon`, `create_by`, `create_time`, `update_by`, `update_time`, `remark`)
VALUES ('集群配置删除', @parentId, 4, '#', '', NULL, 1, 0, 'F', '0', '0', 'dbz:cluster:remove', '#', 'admin', sysdate(), '', NULL, '');
INSERT INTO `ry-vue`.`sys_menu` (`menu_name`, `parent_id`, `order_num`, `path`, `component`, `query`, `is_frame`, `is_cache`, `menu_type`, `visible`, `status`, `perms`, `icon`, `create_by`, `create_time`, `update_by`, `update_time`, `remark`)
VALUES ('集群配置导出', @parentId, 5, '#', '', NULL, 1, 0, 'F', '0', '0', 'dbz:cluster:export', '#', 'admin', sysdate(), '', NULL, '');


-- ------------
-- 3. 缓存列表
-- ------------
insert into `ry-vue`.`sys_menu` (menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark)
values('缓存列表', @parentId0, '3', 'variable', 'dbz/cache/index', 1, 0, 'C', '0', '0', 'dbz:variable:list', 'redis', 'admin', sysdate(), '', null, '变量信息菜单');

-- 按钮父菜单ID
SELECT @parentId := LAST_INSERT_ID();

-- 按钮 SQL
insert into `ry-vue`.`sys_menu` (menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark)
values('缓存列表查询', @parentId, '1',  '#', '', 1, 0, 'F', '0', '0', 'dbz:variable:query',        '#', 'admin', sysdate(), '', null, '');

insert into `ry-vue`.`sys_menu` (menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark)
values('缓存列表新增', @parentId, '2',  '#', '', 1, 0, 'F', '0', '0', 'dbz:variable:add',          '#', 'admin', sysdate(), '', null, '');

insert into `ry-vue`.`sys_menu` (menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark)
values('缓存列表修改', @parentId, '3',  '#', '', 1, 0, 'F', '0', '0', 'dbz:variable:edit',         '#', 'admin', sysdate(), '', null, '');

insert into `ry-vue`.`sys_menu` (menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark)
values('缓存列表删除', @parentId, '4',  '#', '', 1, 0, 'F', '0', '0', 'dbz:variable:remove',       '#', 'admin', sysdate(), '', null, '');

insert into `ry-vue`.`sys_menu` (menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark)
values('缓存列表导出', @parentId, '5',  '#', '', 1, 0, 'F', '0', '0', 'dbz:variable:export',       '#', 'admin', sysdate(), '', null, '');

-- ------------
-- 4. 主题列表
-- ------------
insert into `ry-vue`.`sys_menu` (menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark)
values('主题列表', @parentId0, '4', 'topic', 'dbz/topic/index', 1, 0, 'C', '0', '0', 'dbz:partitions:list', 'redis', 'admin', sysdate(), '', null, '主题列表菜单');

-- 按钮父菜单ID
SELECT @parentId := LAST_INSERT_ID();

-- 按钮 SQL
insert into `ry-vue`.`sys_menu` (menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark)
values('主题列表查询', @parentId, '1',  '#', '', 1, 0, 'F', '0', '0', 'dbz:partitions:query',       '#', 'admin', sysdate(), '', null, '');

insert into `ry-vue`.`sys_menu` (menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark)
values('主题列表新增', @parentId, '2',  '#', '', 1, 0, 'F', '0', '0', 'dbz:partitions:add',        '#', 'admin', sysdate(), '', null, '');

insert into `ry-vue`.`sys_menu` (menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark)
values('主题列表拉取', @parentId, '3',  '#', '', 1, 0, 'F', '0', '0', 'dbz:partitions:edit',         '#', 'admin', sysdate(), '', null, '');

insert into `ry-vue`.`sys_menu` (menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark)
values('主题列表删除', @parentId, '4',  '#', '', 1, 0, 'F', '0', '0', 'dbz:partitions:remove',          '#', 'admin', sysdate(), '', null, '');


-- ------------
-- 5. 偏移量列表
-- ------------
insert into `ry-vue`.`sys_menu` (menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark)
values('偏移量列表', @parentId0, '5', 'offsets', 'dbz/connectors/connectOffsets', 1, 0, 'C', '1', '0', 'dbz:offsets:list', '404', 'admin', sysdate(), '', null, '偏移量列表菜单');

-- 按钮父菜单ID
SELECT @parentId := LAST_INSERT_ID();

-- 按钮 SQL
insert into `ry-vue`.`sys_menu` (menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark)
values('偏移量查询', @parentId, '1',  '#', '', 1, 0, 'F', '0', '0', 'dbz:offsets:query',       '#', 'admin', sysdate(), '', null, '');

insert into `ry-vue`.`sys_menu` (menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark)
values('偏移量新增', @parentId, '2',  '#', '', 1, 0, 'F', '0', '0', 'dbz:offsets:add',        '#', 'admin', sysdate(), '', null, '');

insert into `ry-vue`.`sys_menu` (menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark)
values('偏移量修改', @parentId, '3',  '#', '', 1, 0, 'F', '0', '0', 'dbz:offsets:edit',         '#', 'admin', sysdate(), '', null, '');

insert into `ry-vue`.`sys_menu` (menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark)
values('偏移量删除', @parentId, '4',  '#', '', 1, 0, 'F', '0', '0', 'dbz:offsets:remove',          '#', 'admin', sysdate(), '', null, '');

-- ------------
-- 6. 同步进程
-- ------------
insert into `ry-vue`.`sys_menu` (menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark)
values('同步进程', @parentId0, '6', 'connectors', 'dbz/connectors/index', 1, 0, 'C', '1', '0', 'dbz:connectors:list', 'cascader', 'admin', sysdate(), '', null, '同步进程菜单');

-- 按钮父菜单ID
SELECT @parentId := LAST_INSERT_ID();

-- 按钮 SQL
insert into `ry-vue`.`sys_menu` (menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark)
values('同步进程查询', @parentId, '1',  '#', '', 1, 0, 'F', '0', '0', 'dbz:connectors:query',        '#', 'admin', sysdate(), '', null, '');

insert into `ry-vue`.`sys_menu` (menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark)
values('同步进程新增', @parentId, '2',  '#', '', 1, 0, 'F', '0', '0', 'dbz:connectors:add',          '#', 'admin', sysdate(), '', null, '');

insert into `ry-vue`.`sys_menu` (menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark)
values('同步进程修改', @parentId, '3',  '#', '', 1, 0, 'F', '0', '0', 'dbz:connectors:edit',         '#', 'admin', sysdate(), '', null, '');

insert into `ry-vue`.`sys_menu` (menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark)
values('同步进程删除', @parentId, '4',  '#', '', 1, 0, 'F', '0', '0', 'dbz:connectors:remove',       '#', 'admin', sysdate(), '', null, '');

insert into `ry-vue`.`sys_menu` (menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark)
values('同步进程导出', @parentId, '5',  '#', '', 1, 0, 'F', '0', '0', 'dbz:connectors:export',       '#', 'admin', sysdate(), '', null, '');

-- ------------
-- 7. 同步配置
-- ------------
insert into `ry-vue`.`sys_menu` (menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark)
values('同步配置', @parentId0, '7', 'config', 'dbz/connectors/config', 1, 0, 'C', '1', '0', 'dbz:config:list', 'documentation', 'admin', sysdate(), '', null, '同步配置菜单');

-- 按钮父菜单ID
SELECT @parentId := LAST_INSERT_ID();

-- 按钮 SQL
insert into `ry-vue`.`sys_menu` (menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark)
values('同步配置查询', @parentId, '1',  '#', '', 1, 0, 'F', '0', '0', 'dbz:config:query',        '#', 'admin', sysdate(), '', null, '');

insert into `ry-vue`.`sys_menu` (menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark)
values('同步配置新增', @parentId, '2',  '#', '', 1, 0, 'F', '0', '0', 'dbz:config:add',          '#', 'admin', sysdate(), '', null, '');

insert into `ry-vue`.`sys_menu` (menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark)
values('同步配置修改', @parentId, '3',  '#', '', 1, 0, 'F', '0', '0', 'dbz:config:edit',         '#', 'admin', sysdate(), '', null, '');

insert into `ry-vue`.`sys_menu` (menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark)
values('同步配置删除', @parentId, '4',  '#', '', 1, 0, 'F', '0', '0', 'dbz:config:remove',       '#', 'admin', sysdate(), '', null, '');

insert into `ry-vue`.`sys_menu` (menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark)
values('同步配置导出', @parentId, '5',  '#', '', 1, 0, 'F', '0', '0', 'dbz:config:export',       '#', 'admin', sysdate(), '', null, '');


INSERT INTO `ry-vue`.`sys_menu` (`menu_name`, `parent_id`, `order_num`, `path`, `component`, `query`, `is_frame`, `is_cache`, `menu_type`, `visible`, `status`, `perms`, `icon`, `create_by`, `create_time`, `update_by`, `update_time`, `remark`)
VALUES ('数据结构', 0, 7, 'dbz', NULL, NULL, 1, 0, 'M', '0', '0', NULL, 'example', 'admin', sysdate(), '', NULL, '');
-- 按钮父菜单ID
SELECT @parentId0 := LAST_INSERT_ID();

-- 菜单 SQL
insert into `ry-vue`.`sys_menu` (menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark)
values('结构跟踪', @parentId0, '1', 'change', 'dbz/change/index', 1, 0, 'C', '0', '0', 'dbz:change:list', '#', 'admin', sysdate(), '', null, '结构跟踪菜单');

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