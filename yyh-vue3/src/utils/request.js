/*
 * @Author: yingzi
 * @Date: 2025-08-21 21:51:45
 * @LastEditors: yingzi
 * @LastEditTime: 2025-08-21 22:27:46
 * @Description: 请填写简介
 */
import axios from 'axios'
import { ElNotification , ElMessageBox, ElMessage, ElLoading } from 'element-plus'
import { saveAs } from 'file-saver'
import { tansParams, blobValidate } from '@/utils/ruoyi'
let downloadLoadingInstance;
// 是否显示重新登录
export let isRelogin = { show: false };
//定义一个全局的BASE_URL
const BASE_URL = "http://localhost:8080";

// 白名单
const whiteList = ['/login', '/register', '/forgetPassword', '/privacy'];

axios.defaults.headers['Content-Type'] = 'application/json;charset=utf-8'
// 创建axios实例
const service = axios.create({
  // axios中请求配置有baseURL选项，表示请求URL公共部分
  baseURL: BASE_URL,
  // 超时
  timeout: 10000
})

// request拦截器
service.interceptors.request.use(config => {
  // get请求映射params参数
  if (config.method === 'get' && config.params) {
    let url = config.url + '?' + tansParams(config.params);
    url = url.slice(0, -1);
    config.params = {};
    config.url = url;
  }
  return config
}, error => {
    console.log(error)
    Promise.reject(error)
})

// 响应拦截器
service.interceptors.response.use(res => {
    // 未设置状态码则默认成功状态
    const code = res.data.code || 200;
    const msg = res.msg;

    if (code === 401) {
      if (!isRelogin.show) {
        isRelogin.show = true;
        ElMessageBox.confirm('登录状态已过期，您可以继续留在该页面，或者重新登录', '系统提示', { confirmButtonText: '重新登录', cancelButtonText: '取消', type: 'warning' }).then(() => {
          isRelogin.show = false;
          location.href = '/login';
      }).catch(() => {
        isRelogin.show = false;
      });
    }
      return Promise.reject('无效的会话，或者会话已过期，请重新登录。')
    } else if (code === 500) {
      // ElMessage({ message: msg, type: 'error' })
      ElNotification({
              title: "错误",
              message: msg,
              type: "error",
            });
      //return Promise.reject( msg)
    } else if (code === 601) {
      //ElMessage({ message: msg, type: 'warning' })
      //return Promise.reject(msg)
      ElNotification({
        title: "警告",
        message: msg,
        type: "warning",
      });
    } else if (code !== 200) {
      //ElNotification.error({ title: msg })
      //return Promise.reject('error')
    } else {

    }
    return  Promise.resolve(res.data)
  },
  error => {
    console.log('err' + error)
    return Promise.reject(error)
  }
)

// 通用下载方法
export function download(url, params, filename, config) {
  downloadLoadingInstance = ElLoading.service({ text: "正在下载数据，请稍候", background: "rgba(0, 0, 0, 0.7)", })
  return service.post(url, params, {
    transformRequest: [(params) => { return tansParams(params) }],
    headers: { 'Content-Type': 'application/x-www-form-urlencoded' },
    responseType: 'blob',
    ...config
  }).then(async (data) => {
    const isBlob = blobValidate(data);
    if (isBlob) {
      const blob = new Blob([data])
      saveAs(blob, filename)
    } else {
      const resText = await data.text();
      const rspObj = JSON.parse(resText);
      const errMsg = errorCode[rspObj.code] || rspObj.msg || errorCode['default']
      ElMessage.error(errMsg);
    }
    downloadLoadingInstance.close();
  }).catch((r) => {
    console.error(r)
    ElMessage.error('下载文件出现错误，请联系管理员！')
    downloadLoadingInstance.close();
  })
}
//导出一个获取BASE_URL的函数
export function getBaseURL() {
  return BASE_URL;
}

export default service
