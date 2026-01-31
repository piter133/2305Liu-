import request from '@/utils/request'

// 查询小区列表
export function listJurisdiction(query) {
  return request({
    url: '/neighborhood/getNeighborhoodList',
    method: 'get',
    params: query
  })
}

// 新增小区
export function addJurisdiction(data) {
  return request({
    url: '/neighborhood/addNeighborhood',
    method: 'post',
    data: data
  })
}

// 修改小区
export function updateJurisdiction(data) {
  return request({
    url: '/neighborhood/editNeighborhood',
    method: 'put',
    data: data
  })
}

// 删除小区
export function delJurisdiction(query) {
  return request({
    url: '/neighborhood/deleteNeighborhood',
    method: 'delete',
    params: query
  })
}

// 导入
export function importExcel(data) {
  return request({
    url: '/neighborhood/importNeighborhoodExcel',
    headers: {
      'Content-Type': 'multipart/form-data'
    },
    method: 'post',
    data: data
  })
}

// 获取辖区范围
export function getJurisdiction(query) {
  return request({
    url: '/community-info/getJurisdictionScope',
    method: 'get',
    params: query
  })
}

// 设置辖区范围
export function setJurisdiction(data) {
  return request({
    url: '/community-info/setJurisdictionScope',
    method: 'post',
    data: data
  })
}
