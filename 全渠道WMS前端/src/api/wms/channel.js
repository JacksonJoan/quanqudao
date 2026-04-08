import request from '@/utils/request'

// 查询渠道列表（分页）
export function listChannel(query) {
  return request({
    url: '/wms/channel/list',
    method: 'get',
    params: query
  })
}

// 查询渠道列表（不分页，用于下拉选择）
export function listChannelNoPage(query) {
  return request({
    url: '/wms/channel/listNoPage',
    method: 'get',
    params: query
  })
}

// 查询渠道详细信息
export function getChannel(id) {
  return request({
    url: '/wms/channel/' + id,
    method: 'get'
  })
}

// 新增渠道
export function addChannel(data) {
  return request({
    url: '/wms/channel',
    method: 'post',
    data: data
  })
}

// 修改渠道
export function updateChannel(data) {
  return request({
    url: '/wms/channel',
    method: 'put',
    data: data
  })
}

// 删除渠道
export function delChannel(id) {
  return request({
    url: '/wms/channel/' + id,
    method: 'delete'
  })
}

// 导出渠道数据
export function exportChannel(query) {
  return request({
    url: '/wms/channel/export',
    method: 'post',
    params: query,
    responseType: 'blob'
  })
}
