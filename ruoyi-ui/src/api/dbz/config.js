import request from '@/utils/request'

// 查询同步进程详细
export function getInfo(name) {
  return request({
    url: '/dbz/config/' + name,
    method: 'get'
  })
}
