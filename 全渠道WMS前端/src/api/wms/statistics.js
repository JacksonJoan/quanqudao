import request from '@/utils/request'

// 获取大屏统计总览数据
export function getStatisticsOverview() {
  return request({
    url: '/wms/statistics/overview',
    method: 'get'
  })
}

// 获取库存预警列表
export function getInventoryAlertList() {
  return request({
    url: '/wms/statistics/inventoryAlert',
    method: 'get'
  })
}
