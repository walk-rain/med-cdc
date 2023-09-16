import request from '@/utils/request'

// 查询数据质量-任务执行批次记录列表
export function listInfo(query) {
  return request({
    url: '/dqc/batch/list',
    method: 'get',
    params: query
  })
}

// 查询数据质量-任务执行批次记录详细
export function getInfo(id) {
  return request({
    url: '/dqc/batch/' + id,
    method: 'get'
  })
}

// 新增数据质量-任务执行批次记录
export function addInfo(data) {
  return request({
    url: '/dqc/batch',
    method: 'post',
    data: data
  })
}

// 修改数据质量-任务执行批次记录
export function updateInfo(data) {
  return request({
    url: '/dqc/batch',
    method: 'put',
    data: data
  })
}

// 删除数据质量-任务执行批次记录
export function delInfo(id) {
  return request({
    url: '/dqc/batch/' + id,
    method: 'delete'
  })
}
