drop table if exists dbz_connectors;
create table dbz_connectors (
  id                bigint(20)      not null auto_increment    comment 'id',
  name              varchar(50)     default ''                 comment '名称',
  system_name       varchar(50)     default ''                 comment '所属系统名称',
  state             varchar(20)     default null               comment '运行状态',
  type              varchar(10)     default null               comment '同步类型',
  create_by         varchar(64)     default ''                 comment '创建者',
  create_time 	    datetime                                   comment '创建时间',
  update_by         varchar(64)     default ''                 comment '更新者',
  update_time       datetime                                   comment '更新时间',
  primary key (id)
) engine=innodb auto_increment=200 comment = '同步进程表';
ALTER TABLE `dbz_connectors` ADD UNIQUE (`name`);

CREATE TABLE `dbz_property` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT 'id',
  `connector` varchar(50) DEFAULT '' COMMENT '类型',
  `key` varchar(50) DEFAULT '' COMMENT '配置名称',
  `class` varchar(50) DEFAULT '' COMMENT '配置分类',
  `value_type` varchar(50) DEFAULT '' COMMENT '值类型',
  `default_value` varchar(50) DEFAULT '' COMMENT '默认值',
  `description` varchar(50) DEFAULT '' COMMENT '说明',
  `create_by` varchar(64) DEFAULT '' COMMENT '创建者',
  `create_time` datetime DEFAULT NULL COMMENT '创建时间',
  `update_by` varchar(64) DEFAULT '' COMMENT '更新者',
  `update_time` datetime DEFAULT NULL COMMENT '更新时间',
  PRIMARY KEY (`id`),
  UNIQUE KEY `connector_key` (`connector`, `key`)
) ENGINE=InnoDB AUTO_INCREMENT=16 DEFAULT CHARSET=utf8 COMMENT='同步配置表';
