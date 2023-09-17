import request from '@/utils/request'

// 查询数据质量-任务执行记录列表
export function listLog(query) {
  return request({
    url: '/dqc/log/list',
    method: 'get',
    params: query
  })
}

// 查询数据质量-任务执行记录详细
export function getLog(id) {
  return request({
    url: '/dqc/log/' + id,
    method: 'get'
  })
}

// 新增数据质量-任务执行记录
export function addLog(data) {
  return request({
    url: '/dqc/log',
    method: 'post',
    data: data
  })
}

// 修改数据质量-任务执行记录
export function updateLog(data) {
  return request({
    url: '/dqc/log',
    method: 'put',
    data: data
  })
}

// 删除数据质量-任务执行记录
export function delLog(id) {
  return request({
    url: '/dqc/log/' + id,
    method: 'delete'
  })
}
