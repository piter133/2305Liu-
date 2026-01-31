<!--
 * @Author: yingzi
 * @Date: 2025-08-21 21:41:38
 * @LastEditors: yingzi
 * @LastEditTime: 2025-08-23 10:53:56
 * @Description: 请填写简介
-->
<template>
   <template v-if="twoRouter">
      <div class="app-container">
         <div class="list-box">
            <div class="btns">
               <el-button class="add" @click="handleAdd">
                  <el-icon><Plus /></el-icon>添加店铺
               </el-button>
            </div>
            <div class="table-list">
               <el-table
                  ref="multipleTableRef"
                  :data="tableData"
                  class="table-box"
                  :cell-style="{height: '69px'}"
               >
                  <el-table-column label="序号" width="80" type="index" align="center"/>
                  <el-table-column prop="title" label="店铺名" min-width="100"/>
                  <el-table-column prop="picture" label="主打商品" min-width="120">
                     <template #default="scope">
                        <img :src="attachImageUrl(scope.row.picture)" fit="fill" class="line"/>
                     </template>
                  </el-table-column>
                  <el-table-column prop="launchPage" label="投放页面" min-width="100">
                     <template #default="scope">
                        <span v-if="scope.row.launchPage == 1">banner</span>
                        <span v-else></span>
                     </template>
                  </el-table-column>
                  <el-table-column prop="status" label="状态" min-width="100">
                     <template #default="scope">
                        <el-tag v-if="scope.row.status == 1" type="success" round>上架</el-tag>
                        <el-tag v-else type="info" round>下架</el-tag>
                     </template>
                  </el-table-column>
                  <el-table-column
                     label="操作"
                     fixed="right"
                     width="200"
                  >
                     <template #default="scope">
                     <el-button
                     link
                        style="color:#04849E;"
                     >
                        <span v-if="scope.row.status == 1"  @click="handleAble(scope.row.id)">上架</span>
                        <span v-else  @click="handleEnable(scope.row.id)">下架</span>
                     </el-button>
                     <el-button
                        v-if="scope.row.status != 1"
                        link
                        style="color:#04849E;"
                        @click.stop="handleEdit(scope.row)"
                     >
                        编辑
                     </el-button>
                     <el-button
                        v-if="scope.row.status != 1"
                        link
                        style="color:#ED5F1D;"
                        @click.stop="handleDelete(scope.row.id)"
                     >
                        删除
                     </el-button>
                     </template>
               </el-table-column>
               <template #empty>
                  <img src="../../../assets/images/empty.png" alt="" style="width:160px">
               </template>
                </el-table>
               <pagination
                  class="pagination"
                  :total="total"
                  v-model:page="queryParams.page"
                  v-model:limit="queryParams.limit"
                  @pagination="getList"
               />

    <!-- <el-pagination
      v-model:current-page="currentPage.page"
      v-model:page-size="queryParams.limit"
      :page-sizes="[5, 10, 15, 20]"
      :size="size"
      :disabled="disabled"
      :background="background"
      layout="total, sizes, prev, pager, next, jumper"
      :total="total"
      @size-change="handleSizeChange"
      @current-change="handleCurrentChange"
    /> -->

            </div>
         </div>
      </div>
   </template>

   <template v-else>
      <router-view />
   </template>

</template>

<script setup name="Advertisement">
import { listAdvertisement, delAdvertisement, enableAdvertisement, discontinuedAdvertisement } from "@/api/basicManagement/advertisement";
import { ref, reactive, getCurrentInstance, onMounted, watch} from "vue";
import { useRoute, useRouter } from "vue-router";
const route=useRoute()
const router = useRouter();
const { proxy } = getCurrentInstance();//获取当前实例对象

import { HttpManager } from "@/api/common";
import { id } from "element-plus/es/locales.mjs";

// 表格相关属性
const background = ref(false)
const disabled = ref(false)
const multipleTableRef=ref(null)
const tableData=ref([])
const total=ref(0)
//响应式对象
const queryParams=reactive({
   page: 1,//当前页码
   limit: 5//每页获取数量
})

onMounted(() => {
   twoRouter && getList(); // 当处于列表页时获取列表数据
})

// 获取路径
const getPath = () => {
   return route.path === '/advertisement'
}
const twoRouter = getPath();

// 获取列表数据
const getList = () => {
   listAdvertisement(queryParams).then(res => {
    //打印一下res
    console.log('listAdvertisement res@@',res)
      total.value = res.data.total;
      tableData.value = res.data.records;
   });
};

// 加图片时间戳的作用是在页面刷新之后使浏览器不使用缓存图片
// const changeImageUrl = (url) => {
//    return url + '?t=' + new Date().getTime()
// }
const attachImageUrl= (url) =>{
  return HttpManager.attachImageUrl(url);
}

// 添加广告
const handleAdd = () => {
   router.push({ path: "/basicManagement/advertisement/add" });
};

// 编辑按钮操作
const handleEdit = (row) => {
  router.push({ path: "/basicManagement/advertisement/edit", query: { id: row.id } });
}

// 启用按钮操作
const handleEnable = (advertisementId) => {
   proxy.$modal.confirm('启用后广告将展示在用户端，确定启用？','启用提示').then(function () {
      return enableAdvertisement({advertisementId});
   }).then(() => {
      getList();
      proxy.$modal.msgSuccess("启用成功");
   }).catch(() => {});
}

// 停用按钮操作
const handleAble = (advertisementId) => {
   proxy.$modal.confirm('停用后用户端不再显示，确定停用？','停用提示').then(function () {
      return discontinuedAdvertisement({advertisementId});
   }).then(() => {
      getList();
      proxy.$modal.msgSuccess("停用成功");
   }).catch(() => {});
}

// 删除按钮操作
const handleDelete = (advertisementId) => {
  proxy.$modal.confirm('删除后将清空该广告信息，确定删除?','删除提示').then(function () {
    return delAdvertisement({id: advertisementId});
  }).then(() => {
    getList();
    proxy.$modal.msgSuccess("删除成功");
  }).catch(() => {});
}
</script>

<style lang="scss" scoped>
.app-container{
   height: 100%;
   .list-box{
      width: 100%;
      height: 100%;
      border-radius: 8px;
      padding: 20px;
      background: #FFFFFF;
      .btns{
         .el-button{
            width: 88px;
            font-size: 14px;
            &:hover{
               background: rgba(4, 132, 158, 0.1);
            }
            .el-icon{
               margin-right: 2px;
               font-size: 12px;
            }
         }
         .add{
            border: 1px solid #04849E;
            color: #04849E;
            background: #fff;
         }
      }


   }
}
.search-form{
   width: 100%;
}
.table-list{
   margin-top: 20px;
   position: relative;
   .table-box{
      width: 100%;
      max-height: calc(100vh - 300px);
      overflow-x: hidden;
      overflow-y: auto;
   }
   .pagination{
      margin-right: 50px;
   }
   .line{
      width: 90px;
      height: 45px;
   }
}
.cancle-btn{
   color: #333333;
}
.confirm-btn{
   color: #04849E;
}
</style>
