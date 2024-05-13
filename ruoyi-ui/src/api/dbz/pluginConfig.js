import request from '@/utils/request'

// 查询同步配置列表
export function listConfig(query) {
  return request({
    url: '/dbz/plugin_config/list',
    method: 'get',
    params: query
  })
}

// 查询同步配置详细
export function getConfig(id) {
  return request({
    url: '/dbz/plugin_config/' + id,
    method: 'get'
  })
}

// 新增同步配置
export function addConfig(data) {
  return request({
    url: '/dbz/plugin_config',
    method: 'post',
    data: data
  })
}

// 修改同步配置
export function updateConfig(data) {
  return request({
    url: '/dbz/plugin_config',
    method: 'put',
    data: data
  })
}

// 删除同步配置
export function delConfig(id) {
  return request({
    url: '/dbz/plugin_config/' + id,
    method: 'delete'
  })
}

export function getConfigByPid(pid) {
  return request({
    url: '/dbz/plugin_config/getByPid/' + pid,
    method: 'get'
  })
}

export function pullFromCluster(query) {
  return request({
    url: '/dbz/plugin_config/pullFromCluster',
    method: 'get',
    params: query
  })
}
