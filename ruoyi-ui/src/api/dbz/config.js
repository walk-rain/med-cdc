import request from '@/utils/request'

// 查询同步进程详细
export function getInfo(name) {
  return request({
    url: '/dbz/config/' + name,
    method: 'get'
  })
}

// 查询同步进程状态
export function getStatus(name) {
  return request({
    url: '/dbz/config/status/' + name,
    method: 'get'
  })
}

export function restart(query) {
  return request({
    url: '/dbz/config/restart',
    method: 'get',
    params: query
  })
}
