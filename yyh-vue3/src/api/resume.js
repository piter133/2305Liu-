/*
 * @Author: yingzi
 * @Date: 2025-08-28 16:30:16
 * @LastEditors: yingzi
 * @LastEditTime: 2025-08-28 16:30:16
 * @Description: 简历管理API
 */
import request from '@/utils/request'

// 查询简历列表
export function listResume(query) {
  return request({
    url: '/getResumePage',
    method: 'get',
    params: query
  })
}

// 新增简历
export function addResume(data) {
  return request({
    url: '/addResume',
    method: 'post',
    data: data
  })
}

// 获取简历详情
export function getResume(query) {
  return request({
    url: '/getResumeById',
    method: 'get',
    params: query
  })
}

// 修改简历
export function updateResume(data) {
  return request({
    url: '/updateResume',
    method: 'put',
    data: data
  })
}

// 删除简历 (查询参数方式)
export function delResume(query) {
  return request({
    url: '/deleteResume',
    method: 'delete',
    params: query
  })
}

// 删除简历 (路径参数方式) - 备选方案
export function delResumeById(id) {
  return request({
    url: `/deleteResume/${id}`,
    method: 'delete'
  })
}