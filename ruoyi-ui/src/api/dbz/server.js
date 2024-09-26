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

export function testLogin(query) {
  return request({
    url: '/dbz/server/testLogin',
    method: 'get',
    params: query
  })
}

export function getFileSystemInfo(id) {
  return request({
    url: '/dbz/server/filesystem/' + id,
    method: 'get'
  })
}

export function getCpuUsageInfo(id) {
  return request({
    url: '/dbz/server/cpuUsage/' + id,
    method: 'get'
  })
}

export function getMemoryUsageInfo(id) {
  return request({
    url: '/dbz/server/memoryUsage/' + id,
    method: 'get'
  })
}
