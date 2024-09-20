import request from '@/utils/request'

// 查询同步进程列表
export function listConnectors(query) {
  return request({
    url: '/dbz/connectors/list',
    method: 'get',
    params: query
  })
}

// 查询同步进程详细
export function getConnectors(id) {
  return request({
    url: '/dbz/connectors/' + id,
    method: 'get'
  })
}

// 新增同步进程
export function addConnectors(data) {
  return request({
    url: '/dbz/connectors',
    method: 'post',
    data: data
  })
}

// 修改同步进程
export function updateConnectors(data) {
  return request({
    url: '/dbz/connectors',
    method: 'put',
    data: data
  })
}

// 删除同步进程
export function delConnectors(id) {
  return request({
    url: '/dbz/connectors/' + id,
    method: 'delete'
  })
}

export function listConnectorsByClusterId(id) {
  return request({
    url: '/dbz/connectors/listByClusterId/' + id,
    method: 'get'
  })
}

export function getCountByClusterId(id) {
  return request({
    url: '/dbz/connectors/getCountByClusterId/' + id,
    method: 'get'
  })
}

export function listByStates(query) {
  return request({
    url: '/dbz/connectors/listByStates',
    method: 'get',
    params: query
  })
}

export function refreshDelay(id) {
  return request({
    url: '/dbz/connectors/refreshDelay/' + id,
    method: 'get'
  })
}
