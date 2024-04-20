import request from '@/utils/request'

// 查询主题分区信息列表
export function listPartitions(query) {
  return request({
    url: '/dbz/partitions/list',
    method: 'get',
    params: query
  })
}

// 查询主题分区信息详细
export function getPartitions(id) {
  return request({
    url: '/dbz/partitions/' + id,
    method: 'get'
  })
}

// 新增主题分区信息
export function addPartitions(data) {
  return request({
    url: '/dbz/partitions',
    method: 'post',
    data: data
  })
}

// 修改主题分区信息
export function updatePartitions(data) {
  return request({
    url: '/dbz/partitions',
    method: 'put',
    data: data
  })
}

// 删除主题分区信息
export function delPartitions(id) {
  return request({
    url: '/dbz/partitions/' + id,
    method: 'delete'
  })
}

export function listAll(clusterId) {
  return request({
    url: '/dbz/partitions/listAll/' + clusterId,
    method: 'get'
  })
}

export function truncate() {
  return request({
    url: '/dbz/partitions/truncate',
    method: 'delete'
  })
}


