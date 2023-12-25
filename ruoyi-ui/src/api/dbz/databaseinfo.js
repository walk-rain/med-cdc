import request from '@/utils/request'

export function getVersion(id) {
  return request({
    url: '/dbz/database/info/version/' + id,
    method: 'get'
  })
}

export function getConfig(id) {
  return request({
    url: '/dbz/database/info/config/' + id,
    method: 'get'
  })
}
