//引入全局的样式
import '@/assets/styles/index.scss' // global css

import { createApp } from 'vue'
import App from './App.vue'

//引入element-plus
import ElementPlus from 'element-plus'
import 'element-plus/dist/index.css'
//引入图标
import * as ElementPlusIconsVue from '@element-plus/icons-vue'

import router from '@/router' //引入路由文件
import store from '@/store'  //引入Vuex配置文件

//注册全局组件
import plugins from '@/plugins'

const app = createApp(App)

import { download } from '@/utils/request'

//分页组件
import Pagination from '@/components/Pagination/index.vue'
// 富文本组件
import Editor from "@/components/Editor/index.vue"
//const app = createApp(App)
app.component('Pagination', Pagination)


//全局注册图标
for (const [key, component] of Object.entries(ElementPlusIconsVue)) {
  app.component(key, component)
}

//注册富文本组件
app.component('Editor', Editor)

//应用
app.use(plugins)
app.use(ElementPlus)
app.use(router)
app.use(store)
app.config.globalProperties.download = download//通用的下载方法

app.mount('#app')