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

export function getUsers(query) {
  return request({
    url: '/dbz/database/info/users',
    method: 'get',
    params: query
  })
}

export function getDbaFiles(query) {
  return request({
    url: '/dbz/database/info/dba_files',
    method: 'get',
    params: query
  })
}
