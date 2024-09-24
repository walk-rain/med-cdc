import request from '@/utils/request'

// 查询服务器信息列表
export function listServer(query) {
  return request({
    url: '/dbz/server/list',
    method: 'get',
    params: query
  })
}

// 查询服务器信息详细
export function getServer(id) {
  return request({
    url: '/dbz/server/' + id,
    method: 'get'
  })
}

// 新增服务器信息
export function addServer(data) {
  return request({
    url: '/dbz/server',
    method: 'post',
    data: data
  })
}

// 修改服务器信息
export function updateServer(data) {
  return request({
    url: '/dbz/server',
    method: 'put',
    data: data
  })
}

// 删除服务器信息
export function delServer(id) {
  return request({
    url: '/dbz/server/' + id,
    method: 'delete'
  })
}
