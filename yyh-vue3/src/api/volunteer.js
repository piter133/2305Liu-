import request from '@/utils/request'

// 志愿者列表
export function getVolunteerList(query) {
  return request({
    url: '/volunteer/getVolunteerList',
    method: 'get',
    params: query
  })
}

// 根据服务类型查服务内容
export function  getServiceContent(data){
  return request({
    url:'/service-info/getServiceContent',
    method:'post',
    data
  })
}

// 新增志愿者
export function  addVolunteer(data){
  return request({
    url:'/volunteer/addVolunteer',
    method:'post',
    data
  })
}
// 编辑志愿者
export function  editVolunteer(data){
  return request({
    url:'/volunteer/editVolunteer',
    method:'post',
    data
  })
}

// （批量）通过
export function  passVolunteer(data){
  return request({
    url:'/volunteer/passVolunteer',
    method:'post',
    data
  })
}


// 不通过
export function  notPassVolunteer(data){
  return request({
    url:'/volunteer/notPassVolunteer',
    method:'post',
    data
  })
}

// 拉黑
export function  blacklistVolunteer(data){
  return request({
    url:'/volunteer/blacklistVolunteer',
    method:'post',
    headers: { 'Content-Type': 'multipart/form-data'},
    data
  })
}

// 恢复
export function  recoverVolunteer(data){
  return request({
    url:'/volunteer/recoverVolunteer',
    method:'post',
    headers: { 'Content-Type': 'multipart/form-data'},
    data
  })
}

// 获取志愿者信息详情
export function getVolunteerDetail(query) {
  return request({
    url: '/volunteer/getVolunteerDetails',
    method: 'get',
    params: query
  })
}
