import request from '@/utils/request'

// 查询消费者偏移量历史记录列表
export function listHistory(query) {
  return request({
    url: '/dbz/consumer_offsets_history/list',
    method: 'get',
    params: query
  })
}

// 查询消费者偏移量历史记录详细
export function getHistory(id) {
  return request({
    url: '/dbz/consumer_offsets_history/' + id,
    method: 'get'
  })
}

// 新增消费者偏移量历史记录
export function addHistory(data) {
  return request({
    url: '/dbz/consumer_offsets_history',
    method: 'post',
    data: data
  })
}

// 修改消费者偏移量历史记录
export function updateHistory(data) {
  return request({
    url: '/dbz/consumer_offsets_history',
    method: 'put',
    data: data
  })
}

// 删除消费者偏移量历史记录
export function delHistory(id) {
  return request({
    url: '/dbz/consumer_offsets_history/' + id,
    method: 'delete'
  })
}

export function getConsumerIncrement(query) {
  return request({
    url: '/dbz/consumer_offsets_history/increment',
    method: 'get',
    params: query
  })
}
