import request from '@/utils/request'

// 查询ogg同步进程列表
export function listProcess(query) {
  return request({
    url: '/ogg/process/list',
    method: 'get',
    params: query
  })
}

// 查询ogg同步进程详细
export function getProcess(id) {
  return request({
    url: '/ogg/process/' + id,
    method: 'get'
  })
}

// 新增ogg同步进程
export function addProcess(data) {
  return request({
    url: '/ogg/process',
    method: 'post',
    data: data
  })
}

// 修改ogg同步进程
export function updateProcess(data) {
  return request({
    url: '/ogg/process',
    method: 'put',
    data: data
  })
}

// 删除ogg同步进程
export function delProcess(id) {
  return request({
    url: '/ogg/process/' + id,
    method: 'delete'
  })
}
