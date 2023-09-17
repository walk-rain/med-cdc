-- 菜单 SQL
insert into sys_menu (menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark)
values('数据质量-任务执行批次记录', '2000', '1', 'info', 'dqc/batch/index', 1, 0, 'C', '0', '0', 'system:info:list', '#', 'admin', sysdate(), '', null, '数据质量-任务执行批次记录菜单');

-- 按钮父菜单ID
SELECT @parentId := LAST_INSERT_ID();

-- 按钮 SQL
insert into sys_menu (menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark)
values('数据质量-任务执行批次记录查询', @parentId, '1',  '#', '', 1, 0, 'F', '0', '0', 'dqc:batch:query',        '#', 'admin', sysdate(), '', null, '');

insert into sys_menu (menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark)
values('数据质量-任务执行批次记录新增', @parentId, '2',  '#', '', 1, 0, 'F', '0', '0', 'dqc:batch:add',          '#', 'admin', sysdate(), '', null, '');

insert into sys_menu (menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark)
values('数据质量-任务执行批次记录修改', @parentId, '3',  '#', '', 1, 0, 'F', '0', '0', 'dqc:batch:edit',         '#', 'admin', sysdate(), '', null, '');

insert into sys_menu (menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark)
values('数据质量-任务执行批次记录删除', @parentId, '4',  '#', '', 1, 0, 'F', '0', '0', 'dqc:batch:remove',       '#', 'admin', sysdate(), '', null, '');

insert into sys_menu (menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark)
values('数据质量-任务执行批次记录导出', @parentId, '5',  '#', '', 1, 0, 'F', '0', '0', 'dqc:batch:export',       '#', 'admin', sysdate(), '', null, '');


-- 菜单 SQL
insert into sys_menu (menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark)
values('数据质量-任务执行记录', '2000', '1', 'log', 'dqc/log/index', 1, 0, 'C', '0', '0', 'dqc:log:list', '#', 'admin', sysdate(), '', null, '数据质量-任务执行记录菜单');

-- 按钮父菜单ID
SELECT @parentId := LAST_INSERT_ID();

-- 按钮 SQL
insert into sys_menu (menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark)
values('数据质量-任务执行记录查询', @parentId, '1',  '#', '', 1, 0, 'F', '0', '0', 'dqc:log:query',        '#', 'admin', sysdate(), '', null, '');

insert into sys_menu (menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark)
values('数据质量-任务执行记录新增', @parentId, '2',  '#', '', 1, 0, 'F', '0', '0', 'dqc:log:add',          '#', 'admin', sysdate(), '', null, '');

insert into sys_menu (menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark)
values('数据质量-任务执行记录修改', @parentId, '3',  '#', '', 1, 0, 'F', '0', '0', 'dqc:log:edit',         '#', 'admin', sysdate(), '', null, '');

insert into sys_menu (menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark)
values('数据质量-任务执行记录删除', @parentId, '4',  '#', '', 1, 0, 'F', '0', '0', 'dqc:log:remove',       '#', 'admin', sysdate(), '', null, '');

insert into sys_menu (menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark)
values('数据质量-任务执行记录导出', @parentId, '5',  '#', '', 1, 0, 'F', '0', '0', 'dqc:log:export',       '#', 'admin', sysdate(), '', null, '');