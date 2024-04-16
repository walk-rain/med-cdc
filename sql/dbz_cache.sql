-- 菜单 SQL
insert into sys_menu (menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark)
values('缓存列表', '2057', '1', 'variable', 'system/variable/index', 1, 0, 'C', '0', '0', 'dbz:variable:list', '#', 'admin', sysdate(), '', null, '变量信息菜单');

-- 按钮父菜单ID
SELECT @parentId := LAST_INSERT_ID();

-- 按钮 SQL
insert into sys_menu (menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark)
values('缓存列表查询', @parentId, '1',  '#', '', 1, 0, 'F', '0', '0', 'dbz:variable:query',        '#', 'admin', sysdate(), '', null, '');

insert into sys_menu (menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark)
values('缓存列表新增', @parentId, '2',  '#', '', 1, 0, 'F', '0', '0', 'dbz:variable:add',          '#', 'admin', sysdate(), '', null, '');

insert into sys_menu (menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark)
values('缓存列表修改', @parentId, '3',  '#', '', 1, 0, 'F', '0', '0', 'dbz:variable:edit',         '#', 'admin', sysdate(), '', null, '');

insert into sys_menu (menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark)
values('缓存列表删除', @parentId, '4',  '#', '', 1, 0, 'F', '0', '0', 'dbz:variable:remove',       '#', 'admin', sysdate(), '', null, '');

insert into sys_menu (menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark)
values('缓存列表导出', @parentId, '5',  '#', '', 1, 0, 'F', '0', '0', 'dbz:variable:export',       '#', 'admin', sysdate(), '', null, '');


-- 菜单 SQL
insert into sys_menu (menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark)
values('connect偏移量信息缓存', '3', '1', 'offsets', 'system/offsets/index', 1, 0, 'C', '0', '0', 'system:offsets:list', '#', 'admin', sysdate(), '', null, 'connect偏移量信息缓存菜单');

-- 按钮父菜单ID
SELECT @parentId := LAST_INSERT_ID();

-- 按钮 SQL
insert into sys_menu (menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark)
values('connect偏移量信息缓存查询', @parentId, '1',  '#', '', 1, 0, 'F', '0', '0', 'system:offsets:query',        '#', 'admin', sysdate(), '', null, '');

insert into sys_menu (menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark)
values('connect偏移量信息缓存新增', @parentId, '2',  '#', '', 1, 0, 'F', '0', '0', 'system:offsets:add',          '#', 'admin', sysdate(), '', null, '');

insert into sys_menu (menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark)
values('connect偏移量信息缓存修改', @parentId, '3',  '#', '', 1, 0, 'F', '0', '0', 'system:offsets:edit',         '#', 'admin', sysdate(), '', null, '');

insert into sys_menu (menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark)
values('connect偏移量信息缓存删除', @parentId, '4',  '#', '', 1, 0, 'F', '0', '0', 'system:offsets:remove',       '#', 'admin', sysdate(), '', null, '');

insert into sys_menu (menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark)
values('connect偏移量信息缓存导出', @parentId, '5',  '#', '', 1, 0, 'F', '0', '0', 'system:offsets:export',       '#', 'admin', sysdate(), '', null, '');

-- 菜单 SQL
insert into sys_menu (menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark)
values('消费者偏移量信息缓存', '3', '1', 'offsets', 'system/offsets/index', 1, 0, 'C', '0', '0', 'system:offsets:list', '#', 'admin', sysdate(), '', null, '消费者偏移量信息缓存菜单');

-- 按钮父菜单ID
SELECT @parentId := LAST_INSERT_ID();

-- 按钮 SQL
insert into sys_menu (menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark)
values('消费者偏移量信息缓存查询', @parentId, '1',  '#', '', 1, 0, 'F', '0', '0', 'system:offsets:query',        '#', 'admin', sysdate(), '', null, '');

insert into sys_menu (menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark)
values('消费者偏移量信息缓存新增', @parentId, '2',  '#', '', 1, 0, 'F', '0', '0', 'system:offsets:add',          '#', 'admin', sysdate(), '', null, '');

insert into sys_menu (menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark)
values('消费者偏移量信息缓存修改', @parentId, '3',  '#', '', 1, 0, 'F', '0', '0', 'system:offsets:edit',         '#', 'admin', sysdate(), '', null, '');

insert into sys_menu (menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark)
values('消费者偏移量信息缓存删除', @parentId, '4',  '#', '', 1, 0, 'F', '0', '0', 'system:offsets:remove',       '#', 'admin', sysdate(), '', null, '');

insert into sys_menu (menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark)
values('消费者偏移量信息缓存导出', @parentId, '5',  '#', '', 1, 0, 'F', '0', '0', 'system:offsets:export',       '#', 'admin', sysdate(), '', null, '');

-- 菜单 SQL
insert into sys_menu (menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark)
values('主题分区信息', '3', '1', 'partitions', 'system/partitions/index', 1, 0, 'C', '0', '0', 'system:partitions:list', '#', 'admin', sysdate(), '', null, '主题分区信息菜单');

-- 按钮父菜单ID
SELECT @parentId := LAST_INSERT_ID();

-- 按钮 SQL
insert into sys_menu (menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark)
values('主题分区信息查询', @parentId, '1',  '#', '', 1, 0, 'F', '0', '0', 'system:partitions:query',        '#', 'admin', sysdate(), '', null, '');

insert into sys_menu (menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark)
values('主题分区信息新增', @parentId, '2',  '#', '', 1, 0, 'F', '0', '0', 'system:partitions:add',          '#', 'admin', sysdate(), '', null, '');

insert into sys_menu (menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark)
values('主题分区信息修改', @parentId, '3',  '#', '', 1, 0, 'F', '0', '0', 'system:partitions:edit',         '#', 'admin', sysdate(), '', null, '');

insert into sys_menu (menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark)
values('主题分区信息删除', @parentId, '4',  '#', '', 1, 0, 'F', '0', '0', 'system:partitions:remove',       '#', 'admin', sysdate(), '', null, '');

insert into sys_menu (menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark)
values('主题分区信息导出', @parentId, '5',  '#', '', 1, 0, 'F', '0', '0', 'system:partitions:export',       '#', 'admin', sysdate(), '', null, '');