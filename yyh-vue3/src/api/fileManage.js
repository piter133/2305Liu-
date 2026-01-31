import request from '@/utils/request'

// 查询列表
export function getArchiveList(query) {
  return request({
    url: '/archive/getArchiveList',
    method: 'get',
    params: query
  })
}

//添加档案信息
export function addArchive(data){
  return request({
    url:'/archive/addArchive',
    method:'post',
    data:data
  })
}

//修改档案信息
export function editArchive(data){
  return request({
    url:'/archive/editArchive',
    method:'put',
    data:data
  })
}

//删除档案信息
export function deleteArchive(query){
  return request({
    url:'/archive/deleteArchive',
    method:'delete',
    params:query
  })
}
// 批量导入
export function importExcel(data) {
  return request({
    url: '/archive/importArchiveExcel',
    method: 'post',
    headers: {
      'Content-Type': 'multipart/form-data'
    },
    data: data
  })
}

// 根据id获取档案信息详情
export function getArchiveDetail(query) {
  return request({
    url: '/archive/getArchive',
    method: 'get',
    params: query
  })
}
