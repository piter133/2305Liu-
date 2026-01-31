import request from '@/utils/request'

// 查询用户列表
export function listUser(query) {
  return request({
    url: '/sys/user/getUserPage',
    method: 'get',
    params: query
  })
}

export function adminLogin(data) {
  return request({
    url: '/sys/user/adminLogin',
    method: 'post',
    data: data
  })
}