import request from '@/utils/request'

// 查询connect偏移量信息缓存列表
export function listOffsets(query) {
  return request({
    url: '/dbz/connect-offsets/list',
    method: 'get',
    params: query
  })
}

// 查询connect偏移量信息缓存详细
export function getOffsets(id) {
  return request({
    url: '/dbz/connect-offsets/' + id,
    method: 'get'
  })
}

// 新增connect偏移量信息缓存
export function addOffsets(data) {
  return request({
    url: '/dbz/connect-offsets',
    method: 'post',
    data: data
  })
}

// 修改connect偏移量信息缓存
export function updateOffsets(data) {
  return request({
    url: '/dbz/connect-offsets',
    method: 'put',
    data: data
  })
}

// 删除connect偏移量信息缓存
export function delOffsets(id) {
  return request({
    url: '/dbz/connect-offsets/' + id,
    method: 'delete'
  })
}

export function listAll(clusterId) {
  return request({
    url: '/dbz/connect-offsets/listAll/' + clusterId,
    method: 'get'
  })
}

export function truncate() {
  return request({
    url: '/dbz/connect-offsets/truncate',
    method: 'delete'
  })
}


