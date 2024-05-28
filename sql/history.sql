SET NAMES utf8mb4;
SET FOREIGN_KEY_CHECKS = 0;

CREATE TABLE `dbz_topic_offsets_history` (
    `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
    `cluster_id` bigint NOT NULL COMMENT '集群id',
    `topic_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '主题名称',
    `offset` bigint NOT NULL COMMENT '偏移量',
    `timestamp` datetime DEFAULT NULL COMMENT '时间戳',
    `create_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '创建者',
    `create_time` datetime NOT NULL COMMENT '创建时间',
    `update_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '更新者',
    `update_time` datetime DEFAULT NULL COMMENT '更新时间',
    PRIMARY KEY (`id`),
    KEY `dbz_topic_offsets_history_cluster_fk` (`cluster_id`),
    CONSTRAINT `dbz_topic_offsets_history_cluster_fk` FOREIGN KEY (`cluster_id`) REFERENCES `dbz_cluster` (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci COMMENT='主题偏移量历史记录表';

CREATE TABLE `dbz_consumer_offsets_history` (
    `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
    `cluster_id` bigint NOT NULL COMMENT '集群id',
    `consumer_group` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '消费者组',
    `offset` bigint NOT NULL COMMENT '偏移量',
    `timestamp` datetime DEFAULT NULL COMMENT '时间戳',
    `create_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '创建者',
    `create_time` datetime NOT NULL COMMENT '创建时间',
    `update_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '更新者',
    `update_time` datetime DEFAULT NULL COMMENT '更新时间',
    PRIMARY KEY (`id`),
    KEY `dbz_consumer_offsets_history_cluster_fk` (`cluster_id`),
    CONSTRAINT `dbz_consumer_offsets_history_cluster_fk` FOREIGN KEY (`cluster_id`) REFERENCES `dbz_cluster` (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci COMMENT='消费者偏移量历史记录表';