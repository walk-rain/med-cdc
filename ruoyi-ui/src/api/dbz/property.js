import request from '@/utils/request'

// 查询同步配置列表
export function listProperty(query) {
  return request({
    url: '/dbz/property/list',
    method: 'get',
    params: query
  })
}

// 查询同步配置详细
export function getProperty(id) {
  return request({
    url: '/dbz/property/' + id,
    method: 'get'
  })
}

// 新增同步配置
export function addProperty(data) {
  return request({
    url: '/dbz/property',
    method: 'post',
    data: data
  })
}

// 修改同步配置
export function updateProperty(data) {
  return request({
    url: '/dbz/property',
    method: 'put',
    data: data
  })
}

// 删除同步配置
export function delProperty(id) {
  return request({
    url: '/dbz/property/' + id,
    method: 'delete'
  })
}

export function getPropertyByPid(pid) {
  return request({
    url: '/dbz/property/getByPid/' + pid,
    method: 'get'
  })
}
