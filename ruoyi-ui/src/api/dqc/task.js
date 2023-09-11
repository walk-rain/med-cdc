import request from '@/utils/request'

export function getTaskTime(query) {
  return request({
    url: '/dqc/getTaskTime',
    method: 'get',
    params: query
  })
}

export function getTaskTimePerTypeList(query) {
  return request({
    url: '/dqc/getTaskTimePerTypeList',
    method: 'get',
    params: query
  })
}
