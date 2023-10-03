drop table if exists dbz_connectors;
create table dbz_connectors (
  id                bigint(20)      not null auto_increment    comment 'id',
  cluster_id        bigint(20)      not null                   comment '集群id',
  name              varchar(50)     default ''                 comment '名称',
  system_name       varchar(50)     default ''                 comment '所属系统名称',
  state             varchar(20)     default null               comment '运行状态',
  type              varchar(10)     default null               comment '同步类型',
  create_by         varchar(64)     default ''                 comment '创建者',
  create_time 	    datetime                                   comment '创建时间',
  update_by         varchar(64)     default ''                 comment '更新者',
  update_time       datetime                                   comment '更新时间',
  primary key (`id`),
  CONSTRAINT `dbz_connectors_FK` foreign key (`cluster_id`) references dbz_cluster (`id`)
) engine=innodb auto_increment=200 comment = '同步进程表';
ALTER TABLE `dbz_connectors` ADD UNIQUE (`name`);

drop table if exists dbz_plugin;
CREATE TABLE `dbz_plugin` (
`id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT 'id',
`name` varchar(50) default '' comment '名称',
`type` varchar(10) default null comment '同步类型',
`class_name` varchar(50) DEFAULT '' COMMENT '类名称',
`key` varchar(50) DEFAULT '' COMMENT '配置名称',
`create_by` varchar(64) DEFAULT '' COMMENT '创建者',
`create_time` datetime DEFAULT NULL COMMENT '创建时间',
`update_by` varchar(64) DEFAULT '' COMMENT '更新者',
`update_time` datetime DEFAULT NULL COMMENT '更新时间',
PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=16 DEFAULT CHARSET=utf8 COMMENT='同步插件表';

drop table if exists dbz_property;
CREATE TABLE `dbz_property` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT 'id',
  `pid` bigint(20) NOT NULL COMMENT '插件id',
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
  CONSTRAINT `dbz_property_FK` foreign key (`pid`) references dbz_plugin (`id`),
  UNIQUE KEY `connector_key` (`pid`, `key`)
) ENGINE=InnoDB AUTO_INCREMENT=16 DEFAULT CHARSET=utf8 COMMENT='同步配置表';

-- 菜单 SQL
insert into sys_menu (menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark)
values('同步插件', '2000', '1', 'plugin', 'dbz/plugin/index', 1, 0, 'C', '0', '0', 'dbz:plugin:list', '#', 'admin', sysdate(), '', null, '同步插件菜单');

-- 按钮父菜单ID
SELECT @parentId := LAST_INSERT_ID();

-- 按钮 SQL
insert into sys_menu (menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark)
values('同步插件查询', @parentId, '1',  '#', '', 1, 0, 'F', '0', '0', 'dbz:plugin:query',        '#', 'admin', sysdate(), '', null, '');

insert into sys_menu (menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark)
values('同步插件新增', @parentId, '2',  '#', '', 1, 0, 'F', '0', '0', 'dbz:plugin:add',          '#', 'admin', sysdate(), '', null, '');

insert into sys_menu (menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark)
values('同步插件修改', @parentId, '3',  '#', '', 1, 0, 'F', '0', '0', 'dbz:plugin:edit',         '#', 'admin', sysdate(), '', null, '');

insert into sys_menu (menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark)
values('同步插件删除', @parentId, '4',  '#', '', 1, 0, 'F', '0', '0', 'dbz:plugin:remove',       '#', 'admin', sysdate(), '', null, '');

insert into sys_menu (menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark)
values('同步插件导出', @parentId, '5',  '#', '', 1, 0, 'F', '0', '0', 'dbz:plugin:export',       '#', 'admin', sysdate(), '', null, '');

-- 菜单 SQL
insert into sys_menu (menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark)
values('同步配置', '2000', '1', 'property', 'dbz/property/index', 1, 0, 'C', '0', '0', 'dbz:property:list', '#', 'admin', sysdate(), '', null, '同步配置菜单');

-- 按钮父菜单ID
SELECT @parentId := LAST_INSERT_ID();

-- 按钮 SQL
insert into sys_menu (menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark)
values('同步配置查询', @parentId, '1',  '#', '', 1, 0, 'F', '0', '0', 'dbz:property:query',        '#', 'admin', sysdate(), '', null, '');

insert into sys_menu (menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark)
values('同步配置新增', @parentId, '2',  '#', '', 1, 0, 'F', '0', '0', 'dbz:property:add',          '#', 'admin', sysdate(), '', null, '');

insert into sys_menu (menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark)
values('同步配置修改', @parentId, '3',  '#', '', 1, 0, 'F', '0', '0', 'dbz:property:edit',         '#', 'admin', sysdate(), '', null, '');

insert into sys_menu (menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark)
values('同步配置删除', @parentId, '4',  '#', '', 1, 0, 'F', '0', '0', 'dbz:property:remove',       '#', 'admin', sysdate(), '', null, '');

insert into sys_menu (menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark)
values('同步配置导出', @parentId, '5',  '#', '', 1, 0, 'F', '0', '0', 'dbz:property:export',       '#', 'admin', sysdate(), '', null, '');

drop table if exists dbz_cluster;
CREATE TABLE `dbz_cluster` (
`id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT 'id',
`cluster_name` varchar(50) DEFAULT '' COMMENT '集群名称',
`zk_host` varchar(50) DEFAULT '' COMMENT 'zookeeper主机名',
`zk_port` varchar(50) DEFAULT '' COMMENT 'zookeeper端口',
`bootstrap_servers` varchar(50) DEFAULT '' COMMENT 'kafka连接',
`connect_servers` varchar(50) DEFAULT '' COMMENT 'kafaka connect连接',
`create_by` varchar(64) DEFAULT '' COMMENT '创建者',
`create_time` datetime DEFAULT NULL COMMENT '创建时间',
`update_by` varchar(64) DEFAULT '' COMMENT '更新者',
`update_time` datetime DEFAULT NULL COMMENT '更新时间',
PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=16 DEFAULT CHARSET=utf8 COMMENT='集群配置表';

-- 菜单 SQL
insert into sys_menu (menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark)
values('集群配置', '2000', '1', 'cluster', 'dbz/cluster/index', 1, 0, 'C', '0', '0', 'dbz:cluster:list', '#', 'admin', sysdate(), '', null, '集群配置菜单');

-- 按钮父菜单ID
SELECT @parentId := LAST_INSERT_ID();

-- 按钮 SQL
insert into sys_menu (menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark)
values('集群配置查询', @parentId, '1',  '#', '', 1, 0, 'F', '0', '0', 'dbz:cluster:query',        '#', 'admin', sysdate(), '', null, '');

insert into sys_menu (menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark)
values('集群配置新增', @parentId, '2',  '#', '', 1, 0, 'F', '0', '0', 'dbz:cluster:add',          '#', 'admin', sysdate(), '', null, '');

insert into sys_menu (menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark)
values('集群配置修改', @parentId, '3',  '#', '', 1, 0, 'F', '0', '0', 'dbz:cluster:edit',         '#', 'admin', sysdate(), '', null, '');

insert into sys_menu (menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark)
values('集群配置删除', @parentId, '4',  '#', '', 1, 0, 'F', '0', '0', 'dbz:cluster:remove',       '#', 'admin', sysdate(), '', null, '');

insert into sys_menu (menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark)
values('集群配置导出', @parentId, '5',  '#', '', 1, 0, 'F', '0', '0', 'dbz:cluster:export',       '#', 'admin', sysdate(), '', null, '');

INSERT INTO `ry-vue`.`sys_menu` (`menu_id`, `menu_name`, `parent_id`, `order_num`, `path`, `component`, `query`, `is_frame`, `is_cache`, `menu_type`, `visible`, `status`, `perms`, `icon`, `create_by`, `create_time`, `update_by`, `update_time`, `remark`) VALUES (2000, '数据采集', 0, 5, 'dbz', NULL, NULL, 1, 0, 'M', '0', '0', NULL, 'example', 'admin', '2023-08-09 21:53:17', '', NULL, '');
INSERT INTO `ry-vue`.`sys_menu` (`menu_id`, `menu_name`, `parent_id`, `order_num`, `path`, `component`, `query`, `is_frame`, `is_cache`, `menu_type`, `visible`, `status`, `perms`, `icon`, `create_by`, `create_time`, `update_by`, `update_time`, `remark`) VALUES (2001, '同步进程', 2000, 1, 'connectors', 'dbz/connectors/index', NULL, 1, 0, 'C', '0', '0', 'dbz:connectors:list', 'cascader', 'admin', '2023-08-09 21:53:48', 'admin', '2023-08-09 21:58:35', '同步进程菜单');
INSERT INTO `ry-vue`.`sys_menu` (`menu_id`, `menu_name`, `parent_id`, `order_num`, `path`, `component`, `query`, `is_frame`, `is_cache`, `menu_type`, `visible`, `status`, `perms`, `icon`, `create_by`, `create_time`, `update_by`, `update_time`, `remark`) VALUES (2002, '同步进程查询', 2001, 1, '#', '', NULL, 1, 0, 'F', '0', '0', 'dbz:connectors:query', '#', 'admin', '2023-08-09 21:53:48', 'admin', '2023-08-09 21:57:15', '');
INSERT INTO `ry-vue`.`sys_menu` (`menu_id`, `menu_name`, `parent_id`, `order_num`, `path`, `component`, `query`, `is_frame`, `is_cache`, `menu_type`, `visible`, `status`, `perms`, `icon`, `create_by`, `create_time`, `update_by`, `update_time`, `remark`) VALUES (2003, '同步进程新增', 2001, 2, '#', '', NULL, 1, 0, 'F', '0', '0', 'dbz:connectors:add', '#', 'admin', '2023-08-09 21:53:48', 'admin', '2023-08-09 21:57:20', '');
INSERT INTO `ry-vue`.`sys_menu` (`menu_id`, `menu_name`, `parent_id`, `order_num`, `path`, `component`, `query`, `is_frame`, `is_cache`, `menu_type`, `visible`, `status`, `perms`, `icon`, `create_by`, `create_time`, `update_by`, `update_time`, `remark`) VALUES (2004, '同步进程修改', 2001, 3, '#', '', NULL, 1, 0, 'F', '0', '0', 'dbz:connectors:edit', '#', 'admin', '2023-08-09 21:53:48', 'admin', '2023-08-09 21:57:26', '');
INSERT INTO `ry-vue`.`sys_menu` (`menu_id`, `menu_name`, `parent_id`, `order_num`, `path`, `component`, `query`, `is_frame`, `is_cache`, `menu_type`, `visible`, `status`, `perms`, `icon`, `create_by`, `create_time`, `update_by`, `update_time`, `remark`) VALUES (2005, '同步进程删除', 2001, 4, '#', '', NULL, 1, 0, 'F', '0', '0', 'dbz:connectors:remove', '#', 'admin', '2023-08-09 21:53:48', 'admin', '2023-08-09 21:57:31', '');
INSERT INTO `ry-vue`.`sys_menu` (`menu_id`, `menu_name`, `parent_id`, `order_num`, `path`, `component`, `query`, `is_frame`, `is_cache`, `menu_type`, `visible`, `status`, `perms`, `icon`, `create_by`, `create_time`, `update_by`, `update_time`, `remark`) VALUES (2006, '同步进程导出', 2001, 5, '#', '', NULL, 1, 0, 'F', '0', '0', 'dbz:connectors:export', '#', 'admin', '2023-08-09 21:53:48', 'admin', '2023-08-09 21:57:36', '');
INSERT INTO `ry-vue`.`sys_menu` (`menu_id`, `menu_name`, `parent_id`, `order_num`, `path`, `component`, `query`, `is_frame`, `is_cache`, `menu_type`, `visible`, `status`, `perms`, `icon`, `create_by`, `create_time`, `update_by`, `update_time`, `remark`) VALUES (2007, '同步配置', 2000, 1, 'property', 'dbz/property/index', NULL, 1, 0, 'C', '0', '0', 'dbz:property:list', 'documentation', 'admin', '2023-08-26 22:25:20', 'admin', '2023-08-26 22:26:02', '同步配置菜单');
INSERT INTO `ry-vue`.`sys_menu` (`menu_id`, `menu_name`, `parent_id`, `order_num`, `path`, `component`, `query`, `is_frame`, `is_cache`, `menu_type`, `visible`, `status`, `perms`, `icon`, `create_by`, `create_time`, `update_by`, `update_time`, `remark`) VALUES (2008, '同步配置查询', 2007, 1, '#', '', NULL, 1, 0, 'F', '0', '0', 'system:property:query', '#', 'admin', '2023-08-26 22:25:20', '', NULL, '');
INSERT INTO `ry-vue`.`sys_menu` (`menu_id`, `menu_name`, `parent_id`, `order_num`, `path`, `component`, `query`, `is_frame`, `is_cache`, `menu_type`, `visible`, `status`, `perms`, `icon`, `create_by`, `create_time`, `update_by`, `update_time`, `remark`) VALUES (2009, '同步配置新增', 2007, 2, '#', '', NULL, 1, 0, 'F', '0', '0', 'system:property:add', '#', 'admin', '2023-08-26 22:25:20', '', NULL, '');
INSERT INTO `ry-vue`.`sys_menu` (`menu_id`, `menu_name`, `parent_id`, `order_num`, `path`, `component`, `query`, `is_frame`, `is_cache`, `menu_type`, `visible`, `status`, `perms`, `icon`, `create_by`, `create_time`, `update_by`, `update_time`, `remark`) VALUES (2010, '同步配置修改', 2007, 3, '#', '', NULL, 1, 0, 'F', '0', '0', 'system:property:edit', '#', 'admin', '2023-08-26 22:25:20', '', NULL, '');
INSERT INTO `ry-vue`.`sys_menu` (`menu_id`, `menu_name`, `parent_id`, `order_num`, `path`, `component`, `query`, `is_frame`, `is_cache`, `menu_type`, `visible`, `status`, `perms`, `icon`, `create_by`, `create_time`, `update_by`, `update_time`, `remark`) VALUES (2011, '同步配置删除', 2007, 4, '#', '', NULL, 1, 0, 'F', '0', '0', 'system:property:remove', '#', 'admin', '2023-08-26 22:25:20', '', NULL, '');
INSERT INTO `ry-vue`.`sys_menu` (`menu_id`, `menu_name`, `parent_id`, `order_num`, `path`, `component`, `query`, `is_frame`, `is_cache`, `menu_type`, `visible`, `status`, `perms`, `icon`, `create_by`, `create_time`, `update_by`, `update_time`, `remark`) VALUES (2012, '同步配置导出', 2007, 5, '#', '', NULL, 1, 0, 'F', '0', '0', 'system:property:export', '#', 'admin', '2023-08-26 22:25:20', '', NULL, '');
INSERT INTO `ry-vue`.`sys_menu` (`menu_id`, `menu_name`, `parent_id`, `order_num`, `path`, `component`, `query`, `is_frame`, `is_cache`, `menu_type`, `visible`, `status`, `perms`, `icon`, `create_by`, `create_time`, `update_by`, `update_time`, `remark`) VALUES (2013, '同步插件', 2000, 1, 'plugin', 'dbz/plugin/index', NULL, 1, 0, 'C', '0', '0', 'dbz:plugin:list', 'build', 'admin', '2023-09-02 22:51:12', 'admin', '2023-09-02 22:57:16', '同步插件菜单');
INSERT INTO `ry-vue`.`sys_menu` (`menu_id`, `menu_name`, `parent_id`, `order_num`, `path`, `component`, `query`, `is_frame`, `is_cache`, `menu_type`, `visible`, `status`, `perms`, `icon`, `create_by`, `create_time`, `update_by`, `update_time`, `remark`) VALUES (2014, '同步插件查询', 2013, 1, '#', '', NULL, 1, 0, 'F', '0', '0', 'dbz:plugin:query', '#', 'admin', '2023-09-02 22:51:12', '', NULL, '');
INSERT INTO `ry-vue`.`sys_menu` (`menu_id`, `menu_name`, `parent_id`, `order_num`, `path`, `component`, `query`, `is_frame`, `is_cache`, `menu_type`, `visible`, `status`, `perms`, `icon`, `create_by`, `create_time`, `update_by`, `update_time`, `remark`) VALUES (2015, '同步插件新增', 2013, 2, '#', '', NULL, 1, 0, 'F', '0', '0', 'dbz:plugin:add', '#', 'admin', '2023-09-02 22:51:12', '', NULL, '');
INSERT INTO `ry-vue`.`sys_menu` (`menu_id`, `menu_name`, `parent_id`, `order_num`, `path`, `component`, `query`, `is_frame`, `is_cache`, `menu_type`, `visible`, `status`, `perms`, `icon`, `create_by`, `create_time`, `update_by`, `update_time`, `remark`) VALUES (2016, '同步插件修改', 2013, 3, '#', '', NULL, 1, 0, 'F', '0', '0', 'dbz:plugin:edit', '#', 'admin', '2023-09-02 22:51:12', '', NULL, '');
INSERT INTO `ry-vue`.`sys_menu` (`menu_id`, `menu_name`, `parent_id`, `order_num`, `path`, `component`, `query`, `is_frame`, `is_cache`, `menu_type`, `visible`, `status`, `perms`, `icon`, `create_by`, `create_time`, `update_by`, `update_time`, `remark`) VALUES (2017, '同步插件删除', 2013, 4, '#', '', NULL, 1, 0, 'F', '0', '0', 'dbz:plugin:remove', '#', 'admin', '2023-09-02 22:51:12', '', NULL, '');
INSERT INTO `ry-vue`.`sys_menu` (`menu_id`, `menu_name`, `parent_id`, `order_num`, `path`, `component`, `query`, `is_frame`, `is_cache`, `menu_type`, `visible`, `status`, `perms`, `icon`, `create_by`, `create_time`, `update_by`, `update_time`, `remark`) VALUES (2018, '同步插件导出', 2013, 5, '#', '', NULL, 1, 0, 'F', '0', '0', 'dbz:plugin:export', '#', 'admin', '2023-09-02 22:51:12', '', NULL, '');
INSERT INTO `ry-vue`.`sys_menu` (`menu_id`, `menu_name`, `parent_id`, `order_num`, `path`, `component`, `query`, `is_frame`, `is_cache`, `menu_type`, `visible`, `status`, `perms`, `icon`, `create_by`, `create_time`, `update_by`, `update_time`, `remark`) VALUES (2024, '集群配置', 2000, 1, 'cluster', 'dbz/cluster/index', NULL, 1, 0, 'C', '0', '0', 'dbz:cluster:list', 'druid', 'admin', '2023-09-03 21:55:12', 'admin', '2023-09-03 21:55:52', '集群配置菜单');
INSERT INTO `ry-vue`.`sys_menu` (`menu_id`, `menu_name`, `parent_id`, `order_num`, `path`, `component`, `query`, `is_frame`, `is_cache`, `menu_type`, `visible`, `status`, `perms`, `icon`, `create_by`, `create_time`, `update_by`, `update_time`, `remark`) VALUES (2025, '集群配置查询', 2024, 1, '#', '', NULL, 1, 0, 'F', '0', '0', 'dbz:cluster:query', '#', 'admin', '2023-09-03 21:55:12', '', NULL, '');
INSERT INTO `ry-vue`.`sys_menu` (`menu_id`, `menu_name`, `parent_id`, `order_num`, `path`, `component`, `query`, `is_frame`, `is_cache`, `menu_type`, `visible`, `status`, `perms`, `icon`, `create_by`, `create_time`, `update_by`, `update_time`, `remark`) VALUES (2026, '集群配置新增', 2024, 2, '#', '', NULL, 1, 0, 'F', '0', '0', 'dbz:cluster:add', '#', 'admin', '2023-09-03 21:55:12', '', NULL, '');
INSERT INTO `ry-vue`.`sys_menu` (`menu_id`, `menu_name`, `parent_id`, `order_num`, `path`, `component`, `query`, `is_frame`, `is_cache`, `menu_type`, `visible`, `status`, `perms`, `icon`, `create_by`, `create_time`, `update_by`, `update_time`, `remark`) VALUES (2027, '集群配置修改', 2024, 3, '#', '', NULL, 1, 0, 'F', '0', '0', 'dbz:cluster:edit', '#', 'admin', '2023-09-03 21:55:12', '', NULL, '');
INSERT INTO `ry-vue`.`sys_menu` (`menu_id`, `menu_name`, `parent_id`, `order_num`, `path`, `component`, `query`, `is_frame`, `is_cache`, `menu_type`, `visible`, `status`, `perms`, `icon`, `create_by`, `create_time`, `update_by`, `update_time`, `remark`) VALUES (2028, '集群配置删除', 2024, 4, '#', '', NULL, 1, 0, 'F', '0', '0', 'dbz:cluster:remove', '#', 'admin', '2023-09-03 21:55:12', '', NULL, '');
INSERT INTO `ry-vue`.`sys_menu` (`menu_id`, `menu_name`, `parent_id`, `order_num`, `path`, `component`, `query`, `is_frame`, `is_cache`, `menu_type`, `visible`, `status`, `perms`, `icon`, `create_by`, `create_time`, `update_by`, `update_time`, `remark`) VALUES (2029, '集群配置导出', 2024, 5, '#', '', NULL, 1, 0, 'F', '0', '0', 'dbz:cluster:export', '#', 'admin', '2023-09-03 21:55:12', '', NULL, '');
INSERT INTO `ry-vue`.`sys_menu` (`menu_id`, `menu_name`, `parent_id`, `order_num`, `path`, `component`, `query`, `is_frame`, `is_cache`, `menu_type`, `visible`, `status`, `perms`, `icon`, `create_by`, `create_time`, `update_by`, `update_time`, `remark`) VALUES (2030, '耗时统计', 2000, 2, 'dqc', 'dqc/index', NULL, 1, 0, 'C', '0', '0', 'dqc:list', 'chart', 'admin', '2023-09-10 20:10:22', 'admin', '2023-09-16 22:35:39', '');
INSERT INTO `ry-vue`.`sys_menu` (`menu_id`, `menu_name`, `parent_id`, `order_num`, `path`, `component`, `query`, `is_frame`, `is_cache`, `menu_type`, `visible`, `status`, `perms`, `icon`, `create_by`, `create_time`, `update_by`, `update_time`, `remark`) VALUES (2031, '任务记录', 2000, 1, 'info', 'dqc/batch/index', NULL, 1, 0, 'C', '0', '0', 'system:info:list', 'build', 'admin', '2023-09-16 22:24:44', 'admin', '2023-09-16 22:34:50', '数据质量-任务执行批次记录菜单');
INSERT INTO `ry-vue`.`sys_menu` (`menu_id`, `menu_name`, `parent_id`, `order_num`, `path`, `component`, `query`, `is_frame`, `is_cache`, `menu_type`, `visible`, `status`, `perms`, `icon`, `create_by`, `create_time`, `update_by`, `update_time`, `remark`) VALUES (2032, '数据质量-任务执行批次记录查询', 2031, 1, '#', '', NULL, 1, 0, 'F', '0', '0', 'dqc:batch:query', '#', 'admin', '2023-09-16 22:24:44', '', NULL, '');
INSERT INTO `ry-vue`.`sys_menu` (`menu_id`, `menu_name`, `parent_id`, `order_num`, `path`, `component`, `query`, `is_frame`, `is_cache`, `menu_type`, `visible`, `status`, `perms`, `icon`, `create_by`, `create_time`, `update_by`, `update_time`, `remark`) VALUES (2033, '数据质量-任务执行批次记录新增', 2031, 2, '#', '', NULL, 1, 0, 'F', '0', '0', 'dqc:batch:add', '#', 'admin', '2023-09-16 22:24:44', '', NULL, '');
INSERT INTO `ry-vue`.`sys_menu` (`menu_id`, `menu_name`, `parent_id`, `order_num`, `path`, `component`, `query`, `is_frame`, `is_cache`, `menu_type`, `visible`, `status`, `perms`, `icon`, `create_by`, `create_time`, `update_by`, `update_time`, `remark`) VALUES (2034, '数据质量-任务执行批次记录修改', 2031, 3, '#', '', NULL, 1, 0, 'F', '0', '0', 'dqc:batch:edit', '#', 'admin', '2023-09-16 22:24:45', '', NULL, '');
INSERT INTO `ry-vue`.`sys_menu` (`menu_id`, `menu_name`, `parent_id`, `order_num`, `path`, `component`, `query`, `is_frame`, `is_cache`, `menu_type`, `visible`, `status`, `perms`, `icon`, `create_by`, `create_time`, `update_by`, `update_time`, `remark`) VALUES (2035, '数据质量-任务执行批次记录删除', 2031, 4, '#', '', NULL, 1, 0, 'F', '0', '0', 'dqc:batch:remove', '#', 'admin', '2023-09-16 22:24:45', '', NULL, '');
INSERT INTO `ry-vue`.`sys_menu` (`menu_id`, `menu_name`, `parent_id`, `order_num`, `path`, `component`, `query`, `is_frame`, `is_cache`, `menu_type`, `visible`, `status`, `perms`, `icon`, `create_by`, `create_time`, `update_by`, `update_time`, `remark`) VALUES (2036, '数据质量-任务执行批次记录导出', 2031, 5, '#', '', NULL, 1, 0, 'F', '0', '0', 'dqc:batch:export', '#', 'admin', '2023-09-16 22:24:45', '', NULL, '');
INSERT INTO `ry-vue`.`sys_menu` (`menu_id`, `menu_name`, `parent_id`, `order_num`, `path`, `component`, `query`, `is_frame`, `is_cache`, `menu_type`, `visible`, `status`, `perms`, `icon`, `create_by`, `create_time`, `update_by`, `update_time`, `remark`) VALUES (2037, '任务详细', 2000, 1, 'log', 'dqc/batch/log', NULL, 1, 0, 'C', '0', '0', 'dqc:log:list', 'excel', 'admin', '2023-09-17 20:25:40', 'admin', '2023-09-17 20:31:04', '数据质量-任务执行记录菜单');
INSERT INTO `ry-vue`.`sys_menu` (`menu_id`, `menu_name`, `parent_id`, `order_num`, `path`, `component`, `query`, `is_frame`, `is_cache`, `menu_type`, `visible`, `status`, `perms`, `icon`, `create_by`, `create_time`, `update_by`, `update_time`, `remark`) VALUES (2038, '数据质量-任务执行记录查询', 2037, 1, '#', '', NULL, 1, 0, 'F', '0', '0', 'dqc:log:query', '#', 'admin', '2023-09-17 20:25:40', '', NULL, '');
INSERT INTO `ry-vue`.`sys_menu` (`menu_id`, `menu_name`, `parent_id`, `order_num`, `path`, `component`, `query`, `is_frame`, `is_cache`, `menu_type`, `visible`, `status`, `perms`, `icon`, `create_by`, `create_time`, `update_by`, `update_time`, `remark`) VALUES (2039, '数据质量-任务执行记录新增', 2037, 2, '#', '', NULL, 1, 0, 'F', '0', '0', 'dqc:log:add', '#', 'admin', '2023-09-17 20:25:40', '', NULL, '');
INSERT INTO `ry-vue`.`sys_menu` (`menu_id`, `menu_name`, `parent_id`, `order_num`, `path`, `component`, `query`, `is_frame`, `is_cache`, `menu_type`, `visible`, `status`, `perms`, `icon`, `create_by`, `create_time`, `update_by`, `update_time`, `remark`) VALUES (2040, '数据质量-任务执行记录修改', 2037, 3, '#', '', NULL, 1, 0, 'F', '0', '0', 'dqc:log:edit', '#', 'admin', '2023-09-17 20:25:40', '', NULL, '');
INSERT INTO `ry-vue`.`sys_menu` (`menu_id`, `menu_name`, `parent_id`, `order_num`, `path`, `component`, `query`, `is_frame`, `is_cache`, `menu_type`, `visible`, `status`, `perms`, `icon`, `create_by`, `create_time`, `update_by`, `update_time`, `remark`) VALUES (2041, '数据质量-任务执行记录删除', 2037, 4, '#', '', NULL, 1, 0, 'F', '0', '0', 'dqc:log:remove', '#', 'admin', '2023-09-17 20:25:40', '', NULL, '');
INSERT INTO `ry-vue`.`sys_menu` (`menu_id`, `menu_name`, `parent_id`, `order_num`, `path`, `component`, `query`, `is_frame`, `is_cache`, `menu_type`, `visible`, `status`, `perms`, `icon`, `create_by`, `create_time`, `update_by`, `update_time`, `remark`) VALUES (2042, '数据质量-任务执行记录导出', 2037, 5, '#', '', NULL, 1, 0, 'F', '0', '0', 'dqc:log:export', '#', 'admin', '2023-09-17 20:25:40', '', NULL, '');
