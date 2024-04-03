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

 Date: 29/03/2024 17:18:19
*/

SET NAMES utf8mb4;
SET FOREIGN_KEY_CHECKS = 0;

-- ----------------------------
-- Table structure for process_monitor_config
-- ----------------------------
DROP TABLE IF EXISTS `process_monitor_config`;
CREATE TABLE `process_monitor_config`  (
  `id` int NOT NULL AUTO_INCREMENT COMMENT '主键',
  `sync_type` enum('ogg','debezium') CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '同步类型',
  `ogg_sync_process_id` int NULL DEFAULT NULL COMMENT 'ogg同步进程id',
  `dbz_connector_id` bigint NULL DEFAULT NULL COMMENT 'debezium同步id',
  `monitor_switch` enum('on','off') CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '监控总开关',
  `status_monitor_switch` enum('on','off') CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '状态监控开关',
  `latency_monitor_switch` enum('on','off') CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '延迟监控开关',
  `latency_threshold` bigint NULL DEFAULT NULL COMMENT '延迟阈值',
  `create_by` varchar(64) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_by` varchar(64) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime NULL DEFAULT NULL COMMENT '更新时间',
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `ogg_sync_process_id`(`ogg_sync_process_id` ASC) USING BTREE,
  INDEX `dbz_connector_id`(`dbz_connector_id` ASC) USING BTREE,
  CONSTRAINT `process_monitor_config_ibfk_1` FOREIGN KEY (`ogg_sync_process_id`) REFERENCES `ogg_sync_process` (`id`) ON DELETE RESTRICT ON UPDATE RESTRICT,
  CONSTRAINT `process_monitor_config_ibfk_2` FOREIGN KEY (`dbz_connector_id`) REFERENCES `dbz_connectors` (`id`) ON DELETE RESTRICT ON UPDATE RESTRICT
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '进程监控配置表';

SET FOREIGN_KEY_CHECKS = 1;
