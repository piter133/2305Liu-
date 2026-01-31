<template>
   <div class="app-container">
      <div class="search-box">
         <el-form
          class="search-form"
          ref="searchForm"
          :model="form"
          label-width="80px"
        >
          <el-row :gutter="20">
            <el-col :span="6">
              <el-form-item
                label="姓&nbsp;&nbsp;&nbsp;&nbsp;名"
                prop="name"
              >
                <el-input
                  v-model="form.name"
                  placeholder="请输入"
                />
              </el-form-item>
            </el-col>
            <el-col :span="6">
              <el-form-item
                label="联系电话"
                prop="mobile"
              >
              <el-input
                  v-model="form.mobile"
                  placeholder="请输入"
                />
              </el-form-item>
            </el-col>
            <el-col :span="6">
              <div class="btn-col">
                <el-button class="search-btn" @click="search">
                  查询
                </el-button>
                <el-button @click="reset" class="reset-btn">
                  重置
                </el-button>
              </div>
            </el-col>
          </el-row>
          </el-form>
      </div>
      <div class="list-box">
         <div class="btns">
            <el-button @click="toAdd">
               <el-icon><Plus /></el-icon>添加
            </el-button>
            <el-button class="all-pass" @click="handleListing">
               <div class="neu-button-import"></div>批量导入
            </el-button>
            <el-button class="all-pass" @click="handleDown">
               <div class="neu-button-export"></div>批量导出
            </el-button>
         </div>
         <div class="table-list">
            <el-table
               ref="multipleTableRef"
               :data="tableData"
               class="table-box"
               tooltip-effect="light"
            >
               <el-table-column label="序号" width="60" type="index" align="center" />                 
               <el-table-column prop="name" label="姓名" min-width="120" show-overflow-tooltip/>
               <el-table-column prop="age" label="年龄" min-width="80"/>
               <el-table-column prop="sex" label="性别" min-width="80">
                  <template #default="scope">
                     {{ scope.row.sex==1?'男':'女' }}
                  </template>
               </el-table-column>
               <el-table-column prop="neighborhood" label="居住小区" min-width="180" show-overflow-tooltip/>
               <el-table-column prop="address" label="居住地址"  min-width="180" show-overflow-tooltip/>
               <el-table-column prop="mobile" label="联系电话" min-width="140" show-overflow-tooltip/>
               <el-table-column
                  label="操作"
                  fixed="right"
                  width="120"
               >
                  <template #default="scope">
                  <el-button   
                     link
                     style="color:#04849E;"
                     @click.stop="toEdit(scope.row)"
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
              <!-- 列表为空时展示暂无数据图片 -->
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
      <el-dialog v-model="centerDialogVisible" title="导入提示" width="400" >
         <div class="dialog-content">
            <img src="../../assets/images/download-icon.png" alt="">
            <div class="text">请先下载模板并严格按照模板格式填写后再导入，否则可能会导入失败！</div>
         </div>
         <template #footer>
            <span class="dialog-footer">
            <el-button class="down-btn" @click="handleImportDown">下载模板</el-button>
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

<script setup name="fileManage">
import { getArchiveList,importExcel,deleteArchive } from "@/api/fileManage";
import { ref, reactive, getCurrentInstance,onMounted } from "vue";
import { useRouter } from "vue-router";



const router = useRouter();
const { proxy } = getCurrentInstance();
//表格相关属性
const multipleTableRef=ref(null)
const tableData=ref([])
const total=ref(0)
const queryParams=reactive({
      page: 1,
      limit: 10
   })
const form=reactive({
   mobile : '',
   name :'',
   allergicDrugs :''
})

//添加档案信息
const toAdd=()=>{
   router.push({ path: "/fileManage/AddFileManage" });
};

//编辑档案信息
const toEdit=(row)=> {
   router.push({ path: "/fileManage/EditFileManage" ,query:{ aid: row.id }});
};

//删除档案信息
const handleDelete = (archiveId) => {
   proxy.$modal.confirm('是否确定删除该档案信息?','删除提示').then(function () {
    return deleteArchive({archiveId});
  }).then(() => {
    getList();
    proxy.$modal.msgSuccess("删除成功");
  }).catch(() => {});
}

// 重置
const reset = () => {
   queryParams.page = 1;
   queryParams.limit = 10;
   form.mobile = '';
   form.name='';
   form.allergicDrugs='';
   getList();
};

// 查询
const search = () => {
   queryParams.page = 1;
   queryParams.limit = 10;
   getList();
};

// 获取列表数据
const getList = () => {
   const data={...queryParams,...form}
   getArchiveList(data).then(res => {
      total.value = res.data.total;
      tableData.value = res.data.records;
   });
};
// 批量导出
const handleDown = () => {
   const data={...queryParams,...form}
   proxy.download("/archive/exportArchiveExcel", data,`档案列表.xlsx`);
}
const centerDialogVisible = ref(false)
const fileList=ref([])
// 下载模板
const handleImportDown = () => {
   proxy.download("/archive/downLoadArchiveTemplate", {},`模板_档案管理.xlsx`);
}
// 批量导入弹窗
const handleListing = () => {
   fileList.value = []
   centerDialogVisible.value = true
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

onMounted(()=>{
   getList();//获取列表数据
})
</script>

<style lang="scss" scoped>
.app-container{
  height: 100%;
   .search-box{
      width: 100%;
      height: 72px;
      border-radius: 8px;
      background: #FFFFFF;
      margin-bottom: 20px;
      padding: 20px;
      padding-left: 0px;
      .btn-col{
         float: right;
         .el-button{
            width: 62px;
            border: 1px solid #666666;
         }
      }
      .search-btn{
         background: #04849E;
         box-sizing: border-box;
         border: 1px solid #04849E !important;
         color: #FFFFFF;
         margin-right: 10px;
      }
      .reset-btn{
         background: #FFFFFF;
         box-sizing: border-box;
         border: 1px solid #666666;
         color: #666666;
         font-size: 14px;
         &:hover{
            background: rgba(4, 132, 158, 0.1);
            border: 1px solid #04849E !important;
            color: #04849E;
         }
      }
   }
   .list-box{
      width: 100%;
      height: calc(100% - 92px);
      border-radius: 8px;
      padding: 20px;
      background: #FFFFFF;
      .btns{
         .el-button{
            border: 1px solid #04849E;
            color: #04849E;
            width: 62px;
            margin-right: 20px;
            &:hover{
               background: rgba(4, 132, 158, 0.1);
            }
         .el-icon{
            margin-right: 8px;
         }
      } 
         .all-pass{
            width: 88px ;
         }
      }
     
     
   }
}
.search-form{
   width: 100%;
}
.neu-button-export,.neu-button-import {
   width: 12px;
   height:12px;
   background: url('../../assets/images/export-icon.png') no-repeat;
   background-size: 100% 100%; 
   margin-right: 8px;
}
.neu-button-import{
   background: url('../../assets/images/import-icon.png') no-repeat;
   background-size: 100% 100%; 
}
.table-list{
   margin-top: 20px;
   position: relative;
    .table-box{
      width: 100%;
      max-height: calc(100vh - 370px);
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
:deep(.el-dialog){
   border-radius: 8px;
}
</style>
