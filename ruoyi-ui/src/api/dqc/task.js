import request from '@/utils/request'

export function getTaskTime(query) {
  return request({
    url: '/dqc/getTaskTime',
    method: 'get',
    params: query
  })
}
