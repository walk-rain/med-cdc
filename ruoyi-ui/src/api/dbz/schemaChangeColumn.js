import request from '@/utils/request'

// 查询结构跟踪字段信息列表
export function listColumn(query) {
  return request({
    url: '/dbz/change_column/list',
    method: 'get',
    params: query
  })
}

// 查询结构跟踪字段信息详细
export function getColumn(id) {
  return request({
    url: '/dbz/change_column/' + id,
    method: 'get'
  })
}

// 新增结构跟踪字段信息
export function addColumn(data) {
  return request({
    url: '/dbz/change_column',
    method: 'post',
    data: data
  })
}

// 修改结构跟踪字段信息
export function updateColumn(data) {
  return request({
    url: '/dbz/change_column',
    method: 'put',
    data: data
  })
}

// 删除结构跟踪字段信息
export function delColumn(id) {
  return request({
    url: '/dbz/change_column' + id,
    method: 'delete'
  })
}
