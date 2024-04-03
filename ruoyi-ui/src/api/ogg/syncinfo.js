import request from '@/utils/request'

// 查询ogg部署信息列表
export function listInfo(query) {
  return request({
    url: '/ogg/info/list',
    method: 'get',
    params: query
  })
}

// 查询ogg部署信息详细
export function getInfo(id) {
  return request({
    url: '/ogg/info/' + id,
    method: 'get'
  })
}

// 新增ogg部署信息
export function addInfo(data) {
  return request({
    url: '/ogg/info',
    method: 'post',
    data: data
  })
}

// 修改ogg部署信息
export function updateInfo(data) {
  return request({
    url: '/ogg/info',
    method: 'put',
    data: data
  })
}

// 删除ogg部署信息
export function delInfo(id) {
  return request({
    url: '/ogg/info/' + id,
    method: 'delete'
  })
}
