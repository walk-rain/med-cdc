import request from '@/utils/request'

// 查询进程监控配置列表
export function listConfig(query) {
  return request({
    url: '/alert/config/list',
    method: 'get',
    params: query
  })
}

// 查询进程监控配置详细
export function getConfig(id) {
  return request({
    url: '/alert/config/' + id,
    method: 'get'
  })
}

// 新增进程监控配置
export function addConfig(data) {
  return request({
    url: '/alert/config',
    method: 'post',
    data: data
  })
}

// 修改进程监控配置
export function updateConfig(data) {
  return request({
    url: '/alert/config',
    method: 'put',
    data: data
  })
}

// 删除进程监控配置
export function delConfig(id) {
  return request({
    url: '/alert/config/' + id,
    method: 'delete'
  })
}

export function changeStatus(data) {
  return request({
    url: '/alert/config/changeStatus',
    method: 'put',
    data: data
  })
}
