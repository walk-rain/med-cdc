import request from '@/utils/request'

export function getVersion(id) {
  return request({
    url: '/dbz/database/info/' + id,
    method: 'get'
  })
}
