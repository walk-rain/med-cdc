import request from '@/utils/request'

// 查询同步插件列表
export function listPlugin(query) {
  return request({
    url: '/dbz/plugin/list',
    method: 'get',
    params: query
  })
}

// 查询同步插件详细
export function getPlugin(id) {
  return request({
    url: '/dbz/plugin/' + id,
    method: 'get'
  })
}

// 新增同步插件
export function addPlugin(data) {
  return request({
    url: '/dbz/plugin',
    method: 'post',
    data: data
  })
}

// 修改同步插件
export function updatePlugin(data) {
  return request({
    url: '/dbz/plugin',
    method: 'put',
    data: data
  })
}

// 删除同步插件
export function delPlugin(id) {
  return request({
    url: '/dbz/plugin/' + id,
    method: 'delete'
  })
}

export function pullFromCluster(query) {
  return request({
    url: '/dbz/plugin/pullFromCluster',
    method: 'get',
    params: query
  })
}

export function getPluginByUnique(query) {
  return request({
    url: '/dbz/plugin/get_by_unique',
    method: 'get',
    params: query
  })
}

