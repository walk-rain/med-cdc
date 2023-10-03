/*
 Navicat Premium Data Transfer

 Source Server         : mysql
 Source Server Type    : MySQL
 Source Server Version : 50741 (5.7.41)
 Source Host           : localhost:3306
 Source Schema         : ry-vue

 Target Server Type    : MySQL
 Target Server Version : 50741 (5.7.41)
 File Encoding         : 65001

 Date: 03/10/2023 17:15:00
*/

SET NAMES utf8mb4;
SET FOREIGN_KEY_CHECKS = 0;

-- ----------------------------
-- Table structure for dbz_cluster
-- ----------------------------
DROP TABLE IF EXISTS `dbz_cluster`;
CREATE TABLE `dbz_cluster`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT 'id',
  `cluster_name` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT '' COMMENT '集群名称',
  `zk_host` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT '' COMMENT 'zookeeper主机名',
  `zk_port` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT '' COMMENT 'zookeeper端口',
  `bootstrap_servers` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT '' COMMENT 'kafka连接',
  `connect_servers` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT '' COMMENT 'kafaka connect连接',
  `create_by` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_by` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime NULL DEFAULT NULL COMMENT '更新时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 18 CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '集群配置表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of dbz_cluster
-- ----------------------------
INSERT INTO `dbz_cluster` VALUES (17, 'default', 'localhost', '2181', 'localhost:9092', 'localhost:8083', '', '2023-09-03 21:59:50', '', '2023-09-04 22:18:24');

SET FOREIGN_KEY_CHECKS = 1;
