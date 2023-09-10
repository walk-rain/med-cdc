import request from '@/utils/request'

export function getTaskTimeByType(type) {
  return request({
    url: '/dqc/getTaskTimeByType/' + type,
    method: 'get'
  })
}
