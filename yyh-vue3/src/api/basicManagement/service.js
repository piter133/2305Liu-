import request from '@/utils/request'

// 查询服务列表
export function listService(query) {
  return request({
    url: '/service-info/getServiceInfoList',
    method: 'get',
    params: query
  })
}

// 获取服务类型
export function typeService(query) {
  return request({
    url: '/service-type/getServiceTypeList',
    method: 'get',
    params: query
  })
}

// 新增服务
export function addService(data) {
  return request({
    url: '/service-info/addServiceInfo',
    method: 'post',
    data: data
  })
}

// 获取服务详情
export function getServiceInfoDetails(query) {
  return request({
    url: '/service-info/getServiceInfoDetails',
    method: 'get',
    params: query
  })
}

// 修改服务
export function updateService(data) {
  return request({
    url: '/service-info/editServiceInfo',
    method: 'put',
    data: data
  })
}

// 删除服务
export function delService(query) {
  return request({
    url: '/service-info/deleteServiceInfo',
    method: 'delete',
    params: query
  })
}

// 上架、批量上架
export function listing(data) {
  return request({
    url: '/service-info/shelvesServiceInfo',
    method: 'post',
    data: data
  })
}

// 下架、批量下架
export function delist(data) {
  return request({
    url: '/service-info/offServiceInfo',
    method: 'post',
    data: data
  })
}
