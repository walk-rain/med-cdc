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

export function listTopic(query) {
  return request({
    url: '/dbz/partitions/list_topic',
    method: 'get',
    params: query
  })
}

export function getTopicRecords(query) {
  return request({
    url: '/dbz/partitions/get_topic_records',
    method: 'get',
    params: query
  })
}

export function getTopics(query) {
  return request({
    url: '/dbz/partitions/get_topics',
    method: 'get',
    params: query
  })
}

export function getTopicConfigs(query) {
  return request({
    url: '/dbz/partitions/get_topic_configs',
    method: 'get',
    params: query
  })
}

export function updateTopicConfigs(param, data) {
  return request({
    url: '/dbz/partitions/update_topic_configs',
    method: 'post',
    params: param,
    data: data
  })
}

export function createTopic(data) {
  return request({
    url: '/dbz/partitions/create_topic',
    method: 'post',
    data: data
  })
}

export function deleteTopic(query) {
  return request({
    url: '/dbz/partitions/delete_topic',
    method: 'delete',
    params: query
  })
}

export function deleteCacheTopic(query) {
  return request({
    url: '/dbz/partitions/delete_cache_topic',
    method: 'delete',
    params: query
  })
}

export function getTopicPartitions(query) {
  return request({
    url: '/dbz/partitions/get_topic_partitions',
    method: 'get',
    params: query
  })
}

