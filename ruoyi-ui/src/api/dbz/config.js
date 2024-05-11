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

export function restartWorker(query) {
  return request({
    url: '/dbz/config/restartWorker',
    method: 'get',
    params: query
  })
}

export function start(id) {
  return request({
    url: '/dbz/config/start/' + id,
    method: 'get'
  })
}

export function stop(id) {
  return request({
    url: '/dbz/config/stop/' + id,
    method: 'get'
  })
}

export function restart(id) {
  return request({
    url: '/dbz/config/restart/' + id,
    method: 'get'
  })
}

export function deleteConfig(id) {
  return request({
    url: '/dbz/config/delete/' + id,
    method: 'get'
  })
}

export function update(query) {
  return request({
    url: '/dbz/config/update',
    method: 'get',
    params: query
  })
}

export function create(query) {
  return request({
    url: '/dbz/config/create',
    method: 'get',
    params: query
  })
}

export function getLastConnectOffset(query) {
  return request({
    url: '/dbz/config/last_connect_offset',
    method: 'get',
    params: query
  })
}

export function getLastTopicRecords(query) {
  return request({
    url: '/dbz/config/last_records',
    method: 'get',
    params: query
  })
}

export function getConsumerOffsets(query) {
  return request({
    url: '/dbz/config/consumer_offsets',
    method: 'get',
    params: query
  })
}

export function resetConsumerOffsets(data) {
  return request({
    url: '/dbz/config/reset_consumer_offsets',
    method: 'get',
    params: data
  })
}

export function getSinkOffsets(query) {
  return request({
    url: '/dbz/config/sink_offsets',
    method: 'get',
    params: query
  })
}

export function alterSinkOffsets(param, data) {
  return request({
    url: '/dbz/config/alter_sink_offsets',
    method: 'post',
    params: param,
    data: data
  })
}

export function resetSourceOffset(query) {
  return request({
    url: '/dbz/config/reset_source_offsets',
    method: 'get',
    params: query
  })
}
