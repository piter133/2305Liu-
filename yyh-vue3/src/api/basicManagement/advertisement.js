/*
 * @Author: yingzi
 * @Date: 2025-08-21 21:42:54
 * @LastEditors: yingzi
 * @LastEditTime: 2025-08-21 21:56:07
 * @Description: 请填写简介
 */
import request from '@/utils/request'

// 查询广告列表
export function listAdvertisement(query) {
  return request({
    url: '/advertisement/getAdvertisementList',
    method: 'get',
    params: query
  })
}

// 新增广告
export function addAdvertisement(data) {
  return request({
    url: '/advertisement/addAdvertisement',
    method: 'post',
    data: data
  })
}

// 获取广告详情
export function getAdvertisementDetails(query) {
  return request({
    url: '/advertisement/getAdvertisementDetails',
    method: 'get',
    params: query
  })
}

// 修改广告
export function updateAdvertisement(data) {
  return request({
    url: '/advertisement/updateAdvertisement',
    method: 'put',
    data: data
  })
}

// 删除广告
export function delAdvertisement(query) {
  return request({
    url: '/advertisement/deleteAdvertisement',
    method: 'delete',
    params: query
  })
}

// 启用
export function enableAdvertisement(data) {
  return request({
    url: '/advertisement/enableAdvertisement',
    method: 'post',
    params: data
  })
}

// 停用
export function discontinuedAdvertisement(data) {
  return request({
    url: '/advertisement/discontinuedAdvertisement',
    method: 'post',
    params: data
  })
}
