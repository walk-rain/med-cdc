import request from '@/utils/request'

// 列出所有的表
export function listAllTables(id) {
  return request({
    url: '/dbz/create/' + id,
    method: 'get'
  })
}

export function listProperties(data) {
  return request({
    url: '/dbz/create/listProperties',
    method: 'post',
    data: data
  })
}
