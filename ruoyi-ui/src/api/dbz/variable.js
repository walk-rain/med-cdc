import request from '@/utils/request'

// 查询变量信息列表
export function listVariable(query) {
  return request({
    url: '/dbz/variable/list',
    method: 'get',
    params: query
  })
}

// 查询变量信息详细
export function getVariable(id) {
  return request({
    url: '/dbz/variable/' + id,
    method: 'get'
  })
}

// 新增变量信息
export function addVariable(data) {
  return request({
    url: '/dbz/variable',
    method: 'post',
    data: data
  })
}

// 修改变量信息
export function updateVariable(data) {
  return request({
    url: '/dbz/variable',
    method: 'put',
    data: data
  })
}

// 删除变量信息
export function delVariable(id) {
  return request({
    url: '/dbz/variable/' + id,
    method: 'delete'
  })
}

export function getVariableByName(query) {
  return request({
    url: '/dbz/variable/get_by_name',
    method: 'get',
    params: query
  })
}
