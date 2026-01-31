import { download, getBaseURL } from "../utils/request"

const   HttpManager = {
  //根据图片的url获取图片信息
  attachImageUrl: (url) => `${getBaseURL()}/${url}`,
  //上传图片路径
  uploadUrl: `${getBaseURL()}/sys/file/uploadFile`,
}
export {HttpManager}

//根据图片的URL
// export function showPicture(url) {
//   return `${getBaseURL()}/${url}`
// }
// //上传图片路径
// export function getUploadUrl() {
//   return `${getBaseURL()}/fileManager/uploadFile`
// }