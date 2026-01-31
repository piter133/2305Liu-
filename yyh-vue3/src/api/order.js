import request from '@/utils/request'

// 查询订单列表
export function getOrderInfoList(data) {
  return request({
    url: '/order-info/getOrderInfoList',
    method: 'post',
    data
  })
}

// 订单详情
export function getOrderDetail(query) {
  return request({
    url: '/order-info/getOrderInfo',
    method: 'get',
    params: query
  })
}
// 回访
export function followUp(data) {
  return request({
    url: '/order-info/visitRecords',
    method: 'put',
    data
  })
}
