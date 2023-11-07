import request from '@/utils/request'

// 查询集群配置列表
export function listCluster(query) {
  return request({
    url: '/dbz/cluster/list',
    method: 'get',
    params: query
  })
}

// 查询集群配置详细
export function getCluster(id) {
  return request({
    url: '/dbz/cluster/' + id,
    method: 'get'
  })
}

// 新增集群配置
export function addCluster(data) {
  return request({
    url: '/dbz/cluster',
    method: 'post',
    data: data
  })
}

// 修改集群配置
export function updateCluster(data) {
  return request({
    url: '/dbz/cluster',
    method: 'put',
    data: data
  })
}

// 删除集群配置
export function delCluster(id) {
  return request({
    url: '/dbz/cluster/' + id,
    method: 'delete'
  })
}

export function testZK(data) {
  return request({
    url: '/dbz/cluster/testZK',
    method: 'post',
    data: data,
    timeout: 30000
  })
}
