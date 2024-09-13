import request from '@/utils/request'

// 查询系统信息列表
export function listSystem(query) {
  return request({
    url: '/dbz/system/list',
    method: 'get',
    params: query
  })
}

export function listAllSystem(query) {
  return request({
    url: '/dbz/system/listAll',
    method: 'get',
    params: query
  })
}

// 查询系统信息详细
export function getSystem(id) {
  return request({
    url: '/dbz/system/' + id,
    method: 'get'
  })
}

// 新增系统信息
export function addSystem(data) {
  return request({
    url: '/dbz/system',
    method: 'post',
    data: data
  })
}

// 修改系统信息
export function updateSystem(data) {
  return request({
    url: '/dbz/system',
    method: 'put',
    data: data
  })
}

// 删除系统信息
export function delSystem(id) {
  return request({
    url: '/dbz/system/' + id,
    method: 'delete'
  })
}
