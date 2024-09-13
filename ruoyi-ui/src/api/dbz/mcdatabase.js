import request from '@/utils/request'

// 查询数据库连接信息列表
export function listDatabase(query) {
  return request({
    url: '/dbz/database/list',
    method: 'get',
    params: query
  })
}

export function listAllDatabase(query) {
  return request({
    url: '/dbz/database/listAll',
    method: 'get',
    params: query
  })
}

// 查询数据库连接信息详细
export function getDatabase(id) {
  return request({
    url: '/dbz/database/' + id,
    method: 'get'
  })
}

// 新增数据库连接信息
export function addDatabase(data) {
  return request({
    url: '/dbz/database',
    method: 'post',
    data: data
  })
}

// 修改数据库连接信息
export function updateDatabase(data) {
  return request({
    url: '/dbz/database',
    method: 'put',
    data: data
  })
}

// 删除数据库连接信息
export function delDatabase(id) {
  return request({
    url: '/dbz/database/' + id,
    method: 'delete'
  })
}

// 测试数据库连接
export function test(data) {
  return request({
    url: '/dbz/database/test',
    method: 'post',
    data: data
  })
}

// 获取数据库配置
export function check(data) {
  return request({
    url: '/dbz/database/check',
    method: 'post',
    data: data
  })
}
