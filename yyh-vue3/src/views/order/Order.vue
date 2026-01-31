<template>
   <div class="app-container">
      <div class="search-box">
         <el-form
          class="search-form"
          ref="searchForm"
          :model="form"
          label-width="110px"
        >
          <el-row :gutter="60">
            <el-col :span="8">
              <el-form-item
                label="外卖员姓名"
                prop="volunteerName"
               
              >
                <el-input
                  v-model="form.volunteerName"
                  placeholder="请输入"
                />
              </el-form-item>
            </el-col>
            
            <el-col :span="8">
              <el-form-item
                label="外卖员手机号码"
                prop="volunteerMobile"
              >
              <el-input
                  v-model="form.volunteerMobile"
                  placeholder="请输入"
                />
              </el-form-item>
            </el-col>
            <el-col :span="8">
               <el-form-item
                label="订单编号"
                prop="code"
              >
              <el-input
                  v-model="form.code"
                  placeholder="请输入"
                />
              </el-form-item>
            </el-col>
          </el-row>
          <el-row :gutter="60">
            <el-col :span="8">
              <el-form-item
                label="联系人姓名"
                prop="contactName"
               
              >
                <el-input
                  v-model="form.contactName"
                  placeholder="请输入"
                />
              </el-form-item>
            </el-col>
            
            <el-col :span="8">
              <el-form-item
                label="联系电话"
                prop="contactMobile"
              >
              <el-input
                  v-model="form.contactMobile"
                  placeholder="请输入"
                />
              </el-form-item>
            </el-col>
            <el-col :span="8">
               <el-form-item
                label="订单状态"
                prop="status"
              >
              <el-select v-model="form.status" class="m-2" placeholder="请选择" clearable>
                  <el-option
                     v-for="item in OrderStatusOptions"
                     :key="item.value"
                     :label="item.label"
                     :value="item.value"
                  />
               </el-select>
              </el-form-item>
            </el-col>
          </el-row>
          <el-row :gutter="60">
            <el-col :span="8" >
              <el-form-item
                label="下单时间"
                prop="name"
                class="order-time"
              >
              <el-date-picker
                  v-model="form.orderDate"
                  type="date"
                  placeholder="请选择日期"
                  style="width: 47%;margin-right: 2px;"
                  value-format="YYYY-MM-DD"
               />
                - 
               <el-select v-model="form.orderTime"  placeholder="请选择时段" style="width: 47%;margin-left: 2px;" clearable>
                  <el-option
                     v-for="item in timePeriod"
                     :key="item"
                     :label="item"
                     :value="item"
                  />
               </el-select>
               <el-icon><Clock /></el-icon>
              </el-form-item>
            </el-col>
            
            <!-- <el-col :span="8">
              <el-form-item
                label="服务类型"
                prop="serviceType"
              >
              <el-select v-model="form.serviceType" class="m-2" placeholder="请选择" clearable>
                  <el-option
                     v-for="item in typeOptions"
                     :key="item.value"
                     :label="item.label"
                     :value="item.label"
                  />
               </el-select>
              </el-form-item>
            </el-col> -->
            <el-col :span="8">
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
         <div class="table-list">
            <el-table
               ref="tableRef"
               :data="tableData"
               class="table-box"
               tooltip-effect="light"
            >
               <el-table-column label="序号" width="60" type="index" align="center" />
               <el-table-column prop="code" label="订单编号" show-overflow-tooltip min-width="160"/>
               <el-table-column prop="status" label="订单状态" min-width="100">
                  <template #default="scope">
                     {{ formatterStatus(scope.row.status) }}
                  </template>
               </el-table-column>
               <el-table-column prop="paymentStatus" label="支付状态" min-width="100">
                  <!-- （1已支付 0未支付） -->
                  <template #default="scope">
                     {{ scope.row.paymentStatus==1?'已支付':(scope.row.paymentStatus==0?'未支付':'-') }}
                  </template>
               </el-table-column>
               <el-table-column prop="serviceObjectName" label="联系人"  min-width="100"/>
               <el-table-column prop="volunteerName" label="外卖员" min-width="100">
                  <template #default="scope">
                     {{ scope.row.volunteerName?scope.row.volunteerName:'–' }}
                  </template>
               </el-table-column>
               <el-table-column prop="orderServiceEvaluate.level" label="服务评价">
                  <template #default="scope">
                     {{ scope.row.orderServiceEvaluate?scope.row.orderServiceEvaluate.level+'星':'–' }}
                  </template>
               </el-table-column>
               <el-table-column prop="complaintFlag" label="投诉">
                  <!-- （1有 0无） -->
                  <template #default="scope">
                     <span :style="{color: scope.row.complaintFlag==1? '#ED5F1D' : ''}">{{ scope.row.complaintFlag==1?'有':(scope.row.complaintFlag==0?'无':'–') }}</span>
                  </template>
               </el-table-column>
               <!-- <el-table-column prop="revisitStatus" label="回访状态"> -->
                  <!-- （1已回访 0未回访） -->
                  <!-- <template #default="scope">
                     {{ scope.row.revisitStatus==1?'已回访':(((scope.row.status==4||scope.row.status==5)&&scope.row.revisitStatus==0)?'未回访':'–') }}
                  </template>
               </el-table-column> -->
               <el-table-column
                  label="操作"
                  width="120"
               >
                  <template #default="scope">
                  <el-button   
                     link
                     style="color:#04849E;"
                     @click.stop="toDetail(scope.row)"
                  >
                     详情
                  </el-button>
                  <!-- <el-button   
                     link
                     style="color:#04849E;"
                     @click.stop="toFollowUp(scope.row)"
                     v-if="(scope.row.status==4||scope.row.status==5)&&scope.row.revisitStatus==0"
                  >
                     回访
                  </el-button> -->
                  <!-- <el-button   
                     link
                     style="color:#C5C5C5;cursor: not-allowed;"
                     v-else
                  >
                     回访
                  </el-button>                 -->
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
     
   </div>
</template>

<script setup name="Order">
import { getOrderInfoList } from "@/api/order";
import { typeService } from "@/api/basicManagement/service";
import { onMounted, reactive,ref } from "vue";
import {useRouter} from "vue-router";

const router = useRouter();
const searchForm = ref(null)
const tableRef=ref(null)
const tableData=ref([])
const total=ref(0)
 const queryParams=reactive({
      page: 1, 
      limit: 10
   })
const form = reactive({
      volunteerName: '',//志愿者姓名
      volunteerMobile:'',//志愿者手机号
      contactMobile:'',//联系人电话
      serviceType:'',//服务类型ID
      orderDate:'',//下单日期时间
      orderTime:'',//下单时段
      status:'',//订单状态
      contactName:'',//联系人
      code:''//订单编号
    })
// 时段下拉
const timePeriod=reactive(['08:00-10:00','10:00-12:00','12:00-14:00','14:00-16:00','16:00-18:00','18:00-20:00'])
// 订单状态下拉
// 订单状态（1待付款 2待接单 3待完成 4已完成 5已评价 6已关闭（未付款超时） 7已取消）
const OrderStatusOptions=reactive([
   {
      label:'待付款',
      value:'1'
   }, {
      label:'待接单',
      value:'2'
   }, {
      label:'待完成',
      value:'3'
   }, {
      label:'已完成',
      value:'4'
   }, {
      label:'已评价',
      value:'5'
   }, {
      label:'已关闭',
      value:'6'
   }, {
      label:'已取消',
      value:'7'
   }
])
// 跳转至详情页面
const toDetail=(row)=>{
   const orderId=row.id
   router.push({ path: "/order/orderDetail",query:{orderId} });
}
// 跳转至回访页面
const toFollowUp=(row)=>{
   const orderId=row.id
   router.push({path:'/order/followUp',query:{orderId}})
}
// 获取列表数据
const getList = () => {
   const data={...queryParams,...form}
   getOrderInfoList(data).then(res => {
      total.value = res.data.total;
      tableData.value = res.data.records;
   });
};

// 重置
const reset = () => {
   queryParams.page = 1;
   queryParams.limit = 10;
   form.volunteerName= ''
   form.volunteerMobile=''
   form.contactMobile=''
   form.serviceType=''
   form.orderDate=''
   form.orderTime=''
   form.status=''
   form.contactName=''
   form.code=''
   getList();
};
// 查询
const search = () => {
   queryParams.page = 1;
   queryParams.limit = 10;
   getList();
};
// 格式化订单状态 1待付款 2待接单 3待完成 4已完成 5已评价 6已关闭（未付款超时） 7已取消
const formatterStatus=(status)=>{
   let statusString=''
   switch (status) {
      case 1:
         statusString='待付款'
      break;
      case 2:
         statusString='待接单'
      break;
      case 3:
         statusString='待完成'
      break;
      case 4:
         statusString='已完成'
      break;
      case 5:
         statusString='已评价'
      break;
      case 6:
         statusString='已关闭'
      break;
      case 7:
         statusString='已取消'
      break;
   }
   return statusString;
}
const typeOptions=ref([])
// 获取服务类型
const getTypes = () => {
  typeService().then(res => {
    typeOptions.value = res.data.map(item=>{
      return {
        label: item.name,
        value: item.id
      }
    })
   });
};
onMounted(()=>{//在组件加载的时候执行
   getList();//获取列表数据
   getTypes();//获取服务类型数据
})

</script>

<style lang="scss" scoped>
.app-container{
   height: 100%;
   .search-box{
      width: 100%;
      height: 176px;
      border-radius: 8px;
      background: #FFFFFF;
      margin-bottom: 20px;
      padding: 20px;
      padding-left: 0px;
      .btn-col{
         float: right; 
         .el-button{
            width: 62px;
         }
      }
      .search-btn{
         background: #04849E;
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
      height: calc(100% - 196px);
      border-radius: 8px;
      padding: 20px;
      background: #FFFFFF;
      .btns{
         .el-button{
            border: 1px solid #04849E;
            color: #04849E;
            width: 62px;
            margin-right: 20px;
         .el-icon{
            margin-right: 8px;
         }
      } 
         .all-pass{
            width: 86px ;
         }
      }
     
     
   }
}
.search-form{
   width: 100%;
}

:deep(.el-select){
   width: 100%;
}
.table-list{
   position: relative;
   .table-box{
      width: 100%;
      max-height: calc(100vh - 425px);
      overflow-x: hidden;
      overflow-y: auto;
   }
   .pagination{
      margin-right: 50px;
   }
}
:deep(.el-form-item){
   margin-bottom: 12px !important;
}
.order-time{
   position: relative;
   :deep(.el-select .el-input .el-input__suffix){
      display: none;
   }
   
   :deep(.el-icon:first-child){
         position: absolute;
         color: #999;
         top: 8px !important;
         right:2% !important;
         font-size: 16px; 
   }
   :deep(.el-icon:last-child){
         position: absolute;
         color: #999;
         top: 11px;
         right: 6%;
         font-size: 16px;
      }
}
</style>
