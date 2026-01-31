/*
 * @Author: yingzi
 * @Date: 2025-08-26 13:21:41
 * @LastEditors: yingzi
 * @LastEditTime: 2025-08-26 13:31:21
 * @Description: 请填写简介
 */
/*
 * @Author: yingzi
 * @Date: 2025-08-21 21:42:54
 * @LastEditors: yingzi
 * @LastEditTime: 2025-08-21 21:56:07
 * @Description: 请填写简介
 */
import request from '@/utils/request'

// 查询会员列表
export function listMember(query) {
  return request({
    url: '/getMemberPage',
    method: 'get',
    params: query
  })
}

// 新增会员
export function addMember(data) {
  return request({
    url: '/addMember',
    method: 'post',
    data: data
  })
}

// 获取广告详情
export function getMember(query) {
  return request({
    url: '/getMemberById',
    method: 'get',
    params: query
  })
}

// 修改广告
export function updateMember(data) {
  return request({
    url: '/updateMember',
    method: 'put',
    data: data
  })
}

// 删除广告
export function delMember(query) {
  return request({
    url: '/deleteMember',
    method: 'delete',
    params: query
  })
}
