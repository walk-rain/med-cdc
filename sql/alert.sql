-- 菜单 SQL
insert into sys_menu (menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark)
values('告警配置', '2071', '1', 'config', 'alert/config/index', 1, 0, 'C', '0', '0', 'alert:config:list', '#', 'admin', sysdate(), '', null, '进程监控配置菜单');

-- 按钮父菜单ID
SELECT @parentId := LAST_INSERT_ID();

-- 按钮 SQL
insert into sys_menu (menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark)
values('告警配置查询', @parentId, '1',  '#', '', 1, 0, 'F', '0', '0', 'alert:config:query',        '#', 'admin', sysdate(), '', null, '');

insert into sys_menu (menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark)
values('告警配置新增', @parentId, '2',  '#', '', 1, 0, 'F', '0', '0', 'alert:config:add',          '#', 'admin', sysdate(), '', null, '');

insert into sys_menu (menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark)
values('告警配置修改', @parentId, '3',  '#', '', 1, 0, 'F', '0', '0', 'alert:config:edit',         '#', 'admin', sysdate(), '', null, '');

insert into sys_menu (menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark)
values('告警配置删除', @parentId, '4',  '#', '', 1, 0, 'F', '0', '0', 'alert:config:remove',       '#', 'admin', sysdate(), '', null, '');

insert into sys_menu (menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark)
values('告警配置导出', @parentId, '5',  '#', '', 1, 0, 'F', '0', '0', 'alert:config:export',       '#', 'admin', sysdate(), '', null, '');