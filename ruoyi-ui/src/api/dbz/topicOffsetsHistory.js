import request from '@/utils/request'

// 查询主题偏移量历史记录列表
export function listHistory(query) {
  return request({
    url: '/dbz/topic_offsets_history/list',
    method: 'get',
    params: query
  })
}

// 查询主题偏移量历史记录详细
export function getHistory(id) {
  return request({
    url: '/dbz/topic_offsets_history/' + id,
    method: 'get'
  })
}

// 新增主题偏移量历史记录
export function addHistory(data) {
  return request({
    url: '/dbz/topic_offsets_history',
    method: 'post',
    data: data
  })
}

// 修改主题偏移量历史记录
export function updateHistory(data) {
  return request({
    url: '/dbz/topic_offsets_history',
    method: 'put',
    data: data
  })
}

// 删除主题偏移量历史记录
export function delHistory(id) {
  return request({
    url: '/dbz/topic_offsets_history/' + id,
    method: 'delete'
  })
}

export function getIncrement(query) {
  return request({
    url: '/dbz/topic_offsets_history/increment',
    method: 'get',
    params: query
  })
}
