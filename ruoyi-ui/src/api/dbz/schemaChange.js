import request from '@/utils/request'

// 查询结构跟踪列表
export function listChange(query) {
  return request({
    url: '/dbz/change/list',
    method: 'get',
    params: query
  })
}

// 查询结构跟踪详细
export function getChange(id) {
  return request({
    url: '/dbz/change/' + id,
    method: 'get'
  })
}

// 新增结构跟踪
export function addChange(data) {
  return request({
    url: '/dbz/change',
    method: 'post',
    data: data
  })
}

// 修改结构跟踪
export function updateChange(data) {
  return request({
    url: '/dbz/change',
    method: 'put',
    data: data
  })
}

// 删除结构跟踪
export function delChange(id) {
  return request({
    url: '/dbz/change/' + id,
    method: 'delete'
  })
}

export function pullFromCluster(query) {
  return request({
    url: '/dbz/change/pullFromCluster',
    method: 'get',
    params: query
  })
}

export function truncate() {
  return request({
    url: '/dbz/change/truncate',
    method: 'delete'
  })
}
