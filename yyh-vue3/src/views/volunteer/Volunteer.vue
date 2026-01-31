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
                label="姓名"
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
                label="手机号码"
                prop="mobile"
              >
              <el-input
                  v-model="form.mobile"
                  placeholder="请输入"
                />
              </el-form-item>
            </el-col>
            <el-col :span="6">
               <el-form-item
                label="审核状态"
                prop="auditStatus"
              >
              <el-select v-model="form.auditStatus" placeholder="请选择" clearable>
                  <el-option
                     v-for="item in auditStatusOptions"
                     :key="item.value"
                     :label="item.label"
                     :value="item.value"
                  />
               </el-select>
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
            <el-button class="all-export" @click="handleDown">
               <div class="neu-button-export"></div>批量导出
            </el-button>
            <el-button class="all-pass" @click="handleListing">
                  批量通过
            </el-button>
         </div>
         <div class="table-list">
            <el-table
               ref="multipleTableRef"
               :data="tableData"
               class="table-box"
               @selection-change="handleSelectionChange"
               :row-class-name="tableRowClassName"
               tooltip-effect="light"
            >
               <el-table-column type="selection" width="50" align="center" :selectable="selectable"/>
               <el-table-column label="序号" width="55" type="index" align="center"/>
               <el-table-column prop="name" label="姓名" min-width="85" show-overflow-tooltip/>
               <el-table-column prop="mobile" label="手机号" min-width="120" />
               <el-table-column prop="age" label="年龄" min-width="70"/>
               <el-table-column prop="star" label="星级" min-width="70">
                  <template #default="scope">
                     {{ scope.row.star?scope.row.star:'–' }}
                  </template>
               </el-table-column>
               <el-table-column prop="cumulativeDuration" label="累计时长" min-width="80">
                  <template #default="scope">
                     {{ scope.row.cumulativeDuration?scope.row.cumulativeDuration:'–' }}
                  </template>
               </el-table-column>
               <el-table-column prop="cumulativeSingular" label="累计接单" min-width="80">
                  <template #default="scope">
                     {{ scope.row.cumulativeSingular?scope.row.cumulativeSingular:'–' }}
                  </template>
               </el-table-column>
               <el-table-column prop="certificateFlag" label="是否持证" min-width="80">
                  <template #default="scope">
                     {{ scope.row.certificateFlag==1?'是':'否' }}
                  </template>
               </el-table-column>
               <el-table-column prop="auditStatus" label="审核状态" min-width="90">
                  <template  #default="scope">
                     <el-tag v-if="scope.row.auditStatus == 0" type="warning" round>待审核</el-tag>
                     <el-tag v-if="scope.row.auditStatus == 1" type="success" round>通过</el-tag>
                     <el-tag v-if="scope.row.auditStatus == 2" type="info" round>不通过</el-tag>
                     <el-tag v-if="scope.row.auditStatus == 3" type="danger" round>被拉黑</el-tag>
                  </template>
               </el-table-column>
               <el-table-column
                  label="操作"
                  width="190"
               >
                  <template #default="scope">
                  <el-button   
                     link
                     style="color:#04849E;"
                     @click.stop="toDetail(scope.row)"
                  >
                     详情
                  </el-button>
                  <el-button   
                     link
                     style="color:#04849E;"
                     @click.stop="toPass(scope.row)"
                     v-if="scope.row.auditStatus==0"
                  >
                  通过
                  </el-button>
                  <el-button   
                     link
                     style="color:#ED5F1D;"
                     @click.stop="notPass(scope.row)"
                     v-if="scope.row.auditStatus==0"
                  >
                  不通过
                  </el-button>
                  <el-button   
                     link
                     style="color:#04849E;"
                     @click.stop="toRecover(scope.row)"
                     v-if="scope.row.auditStatus==3"
                  >
                  恢复
                  </el-button>
                  <el-button   
                     link
                     style="color:#ED5F1D;"
                     @click.stop="toBlackList(scope.row)"
                     v-if="scope.row.auditStatus==1"
                  >
                  拉黑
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
     
   </div>
</template>

<script setup name="Volunteer">
import { getVolunteerList,passVolunteer,notPassVolunteer,blacklistVolunteer,recoverVolunteer } from "@/api/volunteer";
import { onMounted, reactive ,getCurrentInstance,ref} from "vue";
import { useRouter } from "vue-router";


const router = useRouter();
const { proxy } = getCurrentInstance();
const tableData=ref([])
  const total=ref(0)
  const queryParams=reactive({
   page: 1,
   limit: 10
})
 const form = reactive({
   name: '',
   mobile:'',
   auditStatus:''
})
// 审核状态下拉
const auditStatusOptions=reactive([
   // 0未审核 1审核通过 2审核未通过 3拉黑
   {
      value:0,
      label:'待审核'
   },{
      value:1,
      label:'审核通过'
   },{
      value:2,
      label:'审核未通过'
   },{
      value:3,
      label:'拉黑'
   },
])

// 跳转至新增外卖员
const toAdd=()=>{
   router.push({ path: "/volunteer/addVolunteer" });
};
// 跳转至详情
const toDetail=(row)=>{
   // 如果为不通过状态，则跳转至不可编辑的详情页面
   if(row.auditStatus == 2){
      router.push({ path: "/volunteer/detail",query: { volunteerId: row.id } });
   }else{
      router.push({ path: "/volunteer/edit",query: { volunteerId: row.id } });  
   }
}

// 获取列表数据
const getList = () => {
   let data={...queryParams,...form}
   getVolunteerList(data).then(res => {
      total.value = res.data.total;
      tableData.value = res.data.records;
   });
};
// 禁用列表中某一行
const selectable=(row)=>{
   if(row.auditStatus==0){
      return true
   }else{
      return false
   }
}
// 如果为拉黑状态，则单行置灰
const tableRowClassName=({row})=>{
   if(row.auditStatus==3){
      return 'disabled-row'
   }
}
// 重置
const reset = () => {
   queryParams.page = 1;
   queryParams.limit = 10;
   form.mobile = '';
   form.name='';
   form.auditStatus='';
   getList();
};
// 查询
const search = () => {
   queryParams.page = 1;
   queryParams.limit = 10;
   getList();
};
// 单个通过外卖员
const toPass=(row)=>{
   let data=[row.id]
   proxy.$modal.confirm('通过后外卖员可以接单，确认审核通过？','系统提示').then(function () {
    return passVolunteer(data);
  }).then(() => {
    getList();
    proxy.$modal.msgSuccess("通过外卖员成功");
  }).catch(() => {
  });
}
// 不通过
const notPass=(row)=>{
   let data=[row.id]
   proxy.$modal.confirm('不通过后外卖员不能接单，确认不通过？','系统提示').then(function () {
      return notPassVolunteer(data);
   }).then(() => {
      getList();
      proxy.$modal.msgSuccess("不通过外卖员成功");
   }).catch(() => {
   });
}
// 拉黑
const toBlackList=(row)=>{
   let data={
      volunteerId:row.id
   }
   proxy.$modal.confirm('拉黑后，该外卖员将不能再提供接单服务，确定拉黑？','拉黑提示').then(function () {
    return blacklistVolunteer(data);
  }).then(() => {
    getList();
    proxy.$modal.msgSuccess("拉黑外卖员成功");
  }).catch(() => {
  });
   
}
// 恢复
const toRecover=(row)=>{
   let data={
      volunteerId:row.id
   }
   proxy.$modal.confirm('恢复身份后外卖员可以继续接单，确认恢复外卖员身份？','系统提示').then(function () {
      return recoverVolunteer(data);
   }).then(() => {
      getList();
      proxy.$modal.msgSuccess("恢复外卖员成功");
   }).catch(() => {
     
   });
}
// 批量通过
const multipleSelection=ref([])
const handleSelectionChange = (val) => {
  multipleSelection.value = val
}
const handleListing = (id) => {
      if (!multipleSelection.value.length) {
         return proxy.$modal.msgWarning("请先勾选选项");
      }
      let ids = []
      multipleSelection.value.forEach(item=>{
         ids.push(item.id)
      })
      proxy.$modal.confirm('确认批量通过所有已选择的外卖员？').then(function () {
         return passVolunteer(ids);
      }).then(() => {
         getList();
         proxy.$modal.msgSuccess("批量通过成功");
      }).catch(() => {
         
      });
   
}

// 批量导出外卖员
const handleDown = () => {
   let volunteerQuery={
      ...queryParams,...form
   }
   proxy.download("/volunteer/exportExcel", volunteerQuery,`外卖员列表.xlsx`);
}

// 格式化服务子类和服务内容
const formatterType=(row)=>{
   let newStr
   newStr=row.join(' , ')
   return newStr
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
            border: 1px solid #666666;
            width: 62px;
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
            width: 86px ;
            margin-left: 0px;
         }
         .all-export{
            width: 88px;
            margin-left: 0px;
         }
      }
      
     
     
   }
}
.search-form{
   width: 100%;
}
.neu-button-export {
   width: 12px;
   height:12px;
   background: url('../../assets/images/export-icon.png') no-repeat;
   background-size: 100% 100%; 
   margin-right: 8px;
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
:deep(.disabled-row){
   background: #F9F9F9;
   color: #BCBCBC;
}
:deep(.el-select){
   width: 100%;
}
</style>
