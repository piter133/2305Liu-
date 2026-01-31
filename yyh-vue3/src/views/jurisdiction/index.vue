<template>
   <div class="app-container">
      <div class="set-range">
         <el-button   
            text
            class="setBtn"
            @click.stop="handleSet"
         >
         设置辖区范围
         </el-button>
      </div>
      <div class="list-box">
         <div class="btns">
            <el-button class="add" @click="handleAdd">
               <el-icon><Plus /></el-icon>添加
            </el-button>
            <el-button class="listing" @click="handleListing">
               <div class="neu-button-import"></div>批量导入
            </el-button>
         </div>
         <div class="table-list">
            <el-table
               ref="multipleTableRef"
               :data="tableData"
               class="table-box"
            >
               <el-table-column label="序号" width="160" type="index" align="center"/>
               <el-table-column prop="name" label="小区名称" min-width="300"/>
               <el-table-column
                  label="操作"
                  fixed="right"
                  width="200"
               >
                  <template #default="scope">
                  <el-button   
                     link
                     style="color:#04849E;"
                     @click.stop="handleEdit(scope.row)"
                  >
                     编辑
                  </el-button>
                  <el-button   
                     link
                     style="color:#ED5F1D;"
                     @click.stop="handleDelete(scope.row.id)"
                  >
                     删除
                  </el-button>
                  </template>
              </el-table-column>
              <template #empty>
                  <img src="../../assets/images/empty.png" alt="" style="width:160px">       
               </template>
            </el-table>
            <pagination
              class="pagination"
              v-show="total > 0"
              :total="total"
              v-model:page="queryParams.page"
              v-model:limit="queryParams.limit"
              @pagination="getList"
            />
         </div>
      </div>
      <el-dialog v-model="dialogFormVisible" :title="title" width="400" @open="getOpen" @close="close" class="add-dialog">
         <el-form ref="form" :model="formData" :rules="formRules">
            <el-form-item label="小区名称" label-width="80px" prop="name">
               <el-input v-model="formData.name" placeholder="请输入" maxlength="20"
                 show-word-limit/>
                 <div class="tips">不超过20个中文字符</div>
            </el-form-item>
         </el-form>
         <template #footer>
         <span class="dialog-footer">
            <el-button @click="dialogFormVisible = false" class="cancel-btn">取消</el-button>
            <el-button type="primary" :loading="loading" @click="handleConfirm" class="save-btn">
               确定
            </el-button>
         </span>
         </template>
      </el-dialog>
      <el-dialog v-model="centerDialogVisible" title="导入提示" width="400">
         <div class="dialog-content">
            <img src="../../assets/images/download-icon.png" alt="">
            <div class="text">请先下载模板并严格按照模板格式填写后再导入，否则可能会导入失败！</div>
         </div>
         <template #footer>
            <span class="dialog-footer">
            <el-button class="down-btn" @click="handleDown">下载模板</el-button>
            <el-upload
               v-model:file-list="fileList"
               class="upload"
               action="#"
               :auto-upload="false"
               :limit="1"
               :show-file-list="false"
               :on-change="handleChange"
            >
               <el-button class="into-btn">批量导入</el-button>
            </el-upload>
            </span>
         </template>
      </el-dialog>
   </div>
</template>

<script setup name="Jurisdiction">
import { listJurisdiction, addJurisdiction, updateJurisdiction, delJurisdiction, importExcel } from "@/api/basicManagement/jurisdiction";

import { ref,reactive,onMounted,getCurrentInstance,nextTick } from "vue";
import { useRouter } from "vue-router";
const router = useRouter();
const { proxy } = getCurrentInstance();

// 表格相关属性
const multipleTableRef=ref(null)
const tableData=ref([])
const total=ref(0)
const queryParams=reactive({
   page: 1,
   limit: 10
})
const centerDialogVisible = ref(false)
const dialogFormVisible = ref(false)
const title = ref('')
const id = ref(null)
const loading = ref(false)
const fileList=ref([])
const formData = reactive({
   name: ''
})
const formRules = {
   name: [{ required: true, trigger: "blur", message: "请输入小区名称" }]
};

onMounted(() => {
   getList(); // 获取列表数据
})

// 获取列表数据
const getList = () => {
   listJurisdiction(queryParams).then(res => {
      total.value = res.data.total;
      tableData.value = res.data.records;
   });
};

// 添加小区
const handleAdd = (row) => {
   title.value = '添加小区'
   id.value = null
   formData.name = ''
   dialogFormVisible.value = true
}

// 批量导入弹窗
const handleListing = () => {
   fileList.value = []
   centerDialogVisible.value = true
}

// 下载模板
const handleDown = () => {
   proxy.download("/neighborhood/downLoadNeighborhoodTemplate", {},`模板_辖区管理.xlsx`);
}

// 批量导入
const handleChange = (file) => {
   const obj = new FormData();
   obj.append("file", file.raw);
   // 导入接口
   importExcel(obj).then((res) => {
   if (res.code == 200) {
      proxy.$modal.msgSuccess("导入成功");
      centerDialogVisible.value = false;
      getList();
   } else {
      proxy.$modal.msgWarning("导入失败");
   }
   })
}

// 编辑小区
const handleEdit = (row) => {
   title.value = '编辑小区'
   id.value = row.id
   formData.name = row.name
   dialogFormVisible.value = true
}

//弹框打开的时
function getOpen() {
  // 移除校验状态
  nextTick(() => {
    proxy.$refs["form"].clearValidate()
  });
}

//关闭弹窗
function close() {
//清除用户输入
  nextTick(() => {
    proxy.$refs["form"].resetFields()
  })
}

// 弹窗确认
const handleConfirm = () => {
  proxy.$refs.form.validate(valid => {
    if (valid) {
      loading.value = true
      if (title.value == '添加小区') {
         const param = {
         "name": formData.name, //小区名称
         }
         addJurisdiction(param).then(res => {
         if (res.code == 200) {
            proxy.$modal.msgSuccess("新增成功");
            loading.value = false;
            dialogFormVisible.value = false;//隐藏弹窗
            getList();//重新查询
         } else {
            proxy.$modal.msgWarning("新增失败");
            loading.value = false;
         }
         }).catch(() => {
         loading.value = false;
         });
      } else {
         const param = {
         "id": id.value, //小区id
         "name": formData.name, //小区名称
         }
         updateJurisdiction(param).then(res => {
         if (res.code == 200) {
            proxy.$modal.msgSuccess("修改成功");
            loading.value = false;
            dialogFormVisible.value = false;
            getList();
         } else {
            proxy.$modal.msgWarning("修改失败");
            loading.value = false;
         }
         }).catch(() => {
         loading.value = false;
         });
      }
    }
  })
}

// 删除按钮操作
const handleDelete = (neighborhoodId) => {
   proxy.$modal.confirm('是否确定删除该小区?','删除提示').then(function () {
    return delJurisdiction({neighborhoodId});
  }).then(() => {
    getList();
    proxy.$modal.msgSuccess("删除成功");
  }).catch(() => {});
}

// 设置辖区范围
const handleSet = () => {
   let routeData = router.resolve({ path: '/jurisdiction/setRadius' });
   window.open(routeData.href, '_blank');
};
</script>

<style lang="scss" scoped>
.app-container{
   height: 100%;
   .set-range{
      width: 100%;
      height: 36px;
      border-radius: 8px;
      background: #F2F8F9;
      margin-bottom: 20px;
      border: 1px solid rgba(4, 132, 158, 0.36);
      .setBtn{
         color:#04849E;
         width: 100%;
         height: 100%;
         font-size: 14px;
         &:hover{
            background: rgba(4, 132, 158, 0.1);
         }
      }
   }
   .list-box{
      width: 100%;
      height: calc(100% - 50px);
      border-radius: 8px;
      padding: 20px;
      background: #FFFFFF;
      .btns{
         .el-button{
           
            font-size: 14px;
            border: 1px solid #04849E;
            color: #04849E;
            background: #fff;
            &:hover{
               background: rgba(4, 132, 158, 0.1);
            }
            .el-icon{
               margin-right: 2px;
               font-size: 12px;
            }
         }
         .add{
            width: 62px;
         }
         .listing{
            width: 88px;
         }
      }
     
     
   }
}
.search-form{
   width: 100%;
}
.neu-button-import {
   width: 12px;
   height:12px;
   background: url('../../../assets/images/export-icon.png') no-repeat;
   background-size: 100% 100%; 
   margin-right: 8px;
}
.neu-button-import{
   background: url('../../../assets/images/import-icon.png') no-repeat;
   background-size: 100% 100%; 
}
.table-list{
   margin-top: 20px;
   position: relative;
   .table-box{
      width: 100%;
      max-height: calc(100vh - 350px);
      overflow-x: hidden;
      overflow-y: auto;
   }
   .pagination{
      margin-right: 50px;
   }
}
.down-btn{
   color: #FFFFFF;
   background: #04849E;
   border: 1px solid #04849E;
}
.upload{
   display: inline-block;
   margin-left: 20px;
}
.into-btn{
   color: #04849E;
   border: 1px solid #04849E;
   &:hover{
      background: rgba(4, 132, 158, 0.1);
   }
}
:deep(.el-dialog__footer){
   text-align: center;
}
.dialog-content{
   display: flex;
   img{
      width:20px;
      height:20px;
      margin-right: 8px;
      margin-top: 4px;
   }
   .text{
      font-size: 14px;
      line-height: 30px;
      color: #999999;
   }
}
.save-btn{
   background: #04849E;
   box-sizing: border-box;
   border: 1px solid #04849E;
   color: #FFFFFF;
   margin-right: 10px;
   width: 72px;
}
.cancel-btn{
   width: 72px;
   &:hover{
   background: rgba(4, 132, 158, 0.1);
   border: 1px solid #04849E;
   color: #04849E;
   }
}
:deep(.el-dialog){
   border-radius: 8px;
}

.tips{
   font-size: 12px;
   color: #999999;
   height: 24px;
   line-height: 32px;
 }

   :deep(.add-dialog .el-dialog__footer){
      text-align: right !important;
   }
:deep(.add-dialog .el-dialog__body){
  border-top: 1px solid #EEEEEE;
}
</style>
