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

 Date: 21/04/2024 11:38:24
*/

SET NAMES utf8mb4;
SET FOREIGN_KEY_CHECKS = 0;

-- ----------------------------
-- Table structure for dbz_connect_offsets
-- ----------------------------
CREATE TABLE `dbz_connect_offsets`  (
    `id` bigint NOT NULL AUTO_INCREMENT COMMENT '自增主键',
    `cluster_id` bigint NOT NULL COMMENT '集群id',
    `topic` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT 'topic名称',
    `key` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT 'key',
    `value` text CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL COMMENT 'value',
    `partition` int NULL DEFAULT NULL COMMENT '分区',
    `offset` bigint NULL DEFAULT NULL COMMENT '偏移量',
    `timestamp` bigint NULL DEFAULT NULL COMMENT '时间戳',
    `create_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '创建者',
    `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
    `update_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '更新者',
    `update_time` datetime NULL DEFAULT NULL COMMENT '更新时间',
    PRIMARY KEY (`id`) USING BTREE,
    UNIQUE INDEX `dbz_connect_offsets_uniq`(`cluster_id` ASC, `key` ASC) USING BTREE,
    CONSTRAINT `dbz_connect_offsets_cluster_fk` FOREIGN KEY (`cluster_id`) REFERENCES `dbz_cluster` (`id`) ON DELETE RESTRICT ON UPDATE RESTRICT
) ENGINE = InnoDB AUTO_INCREMENT = 4 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = 'connect偏移量信息缓存表';

-- ----------------------------
-- Table structure for dbz_consumer_offsets
-- ----------------------------
CREATE TABLE `dbz_consumer_offsets`  (
    `id` bigint NOT NULL AUTO_INCREMENT COMMENT '自增主键',
    `cluster_id` bigint NOT NULL COMMENT '集群id',
    `topic` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT 'topic名称',
    `partition` int NOT NULL COMMENT '分区',
    `start` bigint NULL DEFAULT NULL COMMENT '开始的偏移量',
    `end` bigint NULL DEFAULT NULL COMMENT '结束的偏移量',
    `offset` bigint NULL DEFAULT NULL COMMENT '消费的偏移量',
    `lag` bigint NULL DEFAULT NULL COMMENT '消费延迟',
    `lastCommit` bigint NULL DEFAULT NULL COMMENT '上次提交的时间',
    `create_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '创建者',
    `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
    `update_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '更新者',
    `update_time` datetime NULL DEFAULT NULL COMMENT '更新时间',
    `consumer_group` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '消费者组',
    PRIMARY KEY (`id`) USING BTREE,
    UNIQUE INDEX `dbz_consumer_offsets_uniq`(`cluster_id` ASC, `topic` ASC, `partition` ASC, `consumer_group` ASC) USING BTREE,
    CONSTRAINT `dbz_consumer_offsets_cluster_fk` FOREIGN KEY (`cluster_id`) REFERENCES `dbz_cluster` (`id`) ON DELETE RESTRICT ON UPDATE RESTRICT
) ENGINE = InnoDB AUTO_INCREMENT = 216 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '消费者偏移量信息缓存表';

-- ----------------------------
-- Table structure for dbz_topic_partitions
-- ----------------------------
CREATE TABLE `dbz_topic_partitions`  (
    `id` int NOT NULL AUTO_INCREMENT COMMENT '自增主键',
    `cluster_id` bigint NOT NULL COMMENT '集群id',
    `topic_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '主题名',
    `partition` int NOT NULL COMMENT '分区',
    `start` bigint NULL DEFAULT NULL COMMENT '开始偏移量',
    `end` bigint NULL DEFAULT NULL COMMENT '结束偏移量',
    `last_timestamp` bigint NULL DEFAULT NULL COMMENT '最新时间戳',
    `create_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '创建者',
    `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
    `update_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '更新者',
    `update_time` datetime NULL DEFAULT NULL COMMENT '更新时间',
    PRIMARY KEY (`id`) USING BTREE,
    UNIQUE INDEX `dbz_topic_partition_uniq`(`cluster_id` ASC, `topic_name` ASC, `partition` ASC) USING BTREE,
    CONSTRAINT `dbz_topic_partitions_cluster_fk` FOREIGN KEY (`cluster_id`) REFERENCES `dbz_cluster` (`id`) ON DELETE RESTRICT ON UPDATE RESTRICT
) ENGINE = InnoDB AUTO_INCREMENT = 175 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '主题分区信息表';

-- ----------------------------
-- Table structure for dbz_variable
-- ----------------------------
CREATE TABLE `dbz_variable`  (
    `id` bigint NOT NULL AUTO_INCREMENT COMMENT '自增主键',
    `cluster_id` bigint NOT NULL COMMENT '集群id',
    `variable_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '变量名',
    `variable_type` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '变量类型(“可用状态”，“运行状态”)',
    `variable_value` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '变量值',
    `description` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '说明',
    `create_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '创建者',
    `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
    `update_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '更新者',
    `update_time` datetime NULL DEFAULT NULL COMMENT '更新时间',
    PRIMARY KEY (`id`) USING BTREE,
    UNIQUE INDEX `dbz_variable_uniq`(`cluster_id` ASC, `variable_name` ASC) USING BTREE,
    CONSTRAINT `dbz_variable_cluster_fk` FOREIGN KEY (`cluster_id`) REFERENCES `dbz_cluster` (`id`) ON DELETE RESTRICT ON UPDATE RESTRICT
) ENGINE = InnoDB AUTO_INCREMENT = 6 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '变量信息表';

SET FOREIGN_KEY_CHECKS = 1;

-- ----------------------------
-- Records of dbz_variable
-- ----------------------------
-- BEGIN;
-- INSERT INTO `dbz_variable` (`id`, `variable_name`, `variable_type`, `variable_value`, `description`, `create_by`, `create_time`, `update_by`, `update_time`, `cluster_id`)
-- VALUES (1, 'connect_offsets_cache', 'availability', 'yes', 'connect偏移量缓存', NULL, NULL, NULL, sysdate(), 17),
--        (2, 'consumer_offsets_cache', 'availability', 'yes', '消费着偏移量缓存', NULL, NULL, NULL, sysdate(), 17),
--        (3, 'connect_offsets_cache_recieve', 'runingstatus', 'yes', NULL, NULL, NULL, NULL, sysdate(), 17),
--        (4, 'consumer_offsets_cache_recieve', 'runingstatus', 'yes', NULL, NULL, NULL, NULL, sysdate(), 17),
--        (5, 'topic_partitions_cache', 'availability', 'yes', '主题分区缓存', NULL, NULL, NULL, sysdate(), 17);
-- COMMIT;