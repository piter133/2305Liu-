<template>
  <div class="app-container">
    <div class="content">
      <div class="top-title">
        <div class="item"></div>
        <div class="item-desc">订单信息</div>
      </div>
      <div class="bottom-content">
        <el-row :gutter="20">
          <el-col :span="10">
            <div class="info-item">
              <span class="info-desc">订单编号：</span>{{ orderInfoDetail.code }}
            </div>
            <div class="info-item">
              <span class="info-desc">支付状态：</span>{{ orderInfoDetail.paymentStatus==1?'已支付':'未支付' }}
            </div>
            <div class="info-item">
              <span class="info-desc">联&nbsp;&nbsp;系&nbsp;&nbsp;人：</span>{{ orderInfoDetail.contactName }}
            </div>
          </el-col>
          <el-col :span="10">
            <div class="info-item">
              <span class="info-desc">下单时间：</span>{{ orderInfoDetail.orderTime }}
            </div>
            <div class="info-item">
              <span class="info-desc">订单状态：</span>{{ formatterStatus(orderInfoDetail.status) }}
            </div>
            <div class="info-item">
              <span class="info-desc">联系电话：</span>{{ orderInfoDetail.contactMobile }}
            </div>
          </el-col>
        </el-row>
        <el-row >
          <el-col><div class="info-item">
              <span class="info-desc">特殊提示：</span>{{ orderInfoDetail.note?formatterNote(orderInfoDetail.note):'无' }}
            </div></el-col>
        </el-row>

      </div>
      <div class="top-title">
        <div class="item"></div>
        <div class="item-desc">服务信息</div>
      </div>
      <div class="bottom-content">
        <el-row :gutter="20">
          <el-col :span="10">
            <div class="info-item">
              <span class="info-desc">联系人：</span>{{ orderInfoDetail.serviceObjectName }}
            </div>
          </el-col>
        </el-row>
        <el-row :gutter="20">
          <el-col :span="10">
            <div class="info-item">
              <span class="info-desc">送达时间：</span>{{ orderInfoDetail.serviceStartTime }}
            </div>
          </el-col>
        </el-row>
        <el-row :gutter="20">
          <el-col>
            <div class="info-item rate-info">
              <span class="info-desc">服务评价：</span>
              <el-rate v-model="rateVal" size="large" disabled  />
            </div>
            <div class="rate-box">
                {{ orderInfoDetail.orderServiceEvaluate?orderInfoDetail.orderServiceEvaluate.comment:'暂无评价内容' }}
              </div>
          </el-col>
        </el-row>
        <el-row :gutter="20">
          <el-col :span="10">
            <div class="info-item">
              <span class="info-desc">下单时间：</span>{{ orderInfoDetail.signInTime?orderInfoDetail.signInTime:'–' }}
            </div>
          </el-col>
          <el-col :span="10">
            <div class="info-item">
              <span class="info-desc">送达时间：</span>{{ orderInfoDetail.signOutTime?orderInfoDetail.signOutTime:'–' }}
            </div>
          </el-col>
        </el-row>
        <div class="info-item">
            <span class="info-desc">送达照片：</span>  {{ imgFlag }}
        </div>
        <div class="pic-box">
          <div class="pic-item" v-for="(item,index) in orderInfoDetail.imageList" :key="index">
            <el-image 
              style=" width: 220px; 
    height: 120px;border-radius: 6px;" 
              :src="item.image" 
               />
          </div>
         
        </div>
      </div>
    </div>
     
    
  </div>
</template>

<script setup name="orderDetail">
import { getOrderDetail } from "@/api/order";
import { onMounted,ref,reactive } from "vue";
import { useRoute,useRouter } from "vue-router";
const route = useRoute();
const router = useRouter();
const rateVal=ref(0)
// 接收列表页面传递过来的订单id
const orderId = route.query.orderId;
const orderInfoDetail=ref({})
const imgFlag=ref('')
// 获取详情信息
const getDetail=()=>{
  let data={oid:orderId}
  getOrderDetail(data).then(res => {
    orderInfoDetail.value=res.data
    rateVal.value=orderInfoDetail.value.orderServiceEvaluate?orderInfoDetail.value.orderServiceEvaluate.level:0
    imgFlag.value=orderInfoDetail.value.imageList.length?'':'暂无服务照片'
   });

}
onMounted(()=>{
  getDetail();//获取订单详情数据
})
// 格式化订单状态 1待付款 2待接单 3待完成 4已完成 5已评价 6已关闭（未付款超时） 7已取消
const formatterStatus=(status)=>{
   var statusString=''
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
// 特殊提示100字处理
const formatterNote=(note)=>{
  if(String(note).length>100){
    return note.slice(0,100)+'...'
  }else{
    return note
  }

}
</script>

<style lang="scss" scoped>
.app-container{
  height: 100%;
  overflow-y: auto;
  
  .content{
    width: 100%;
    min-height: 100%;
    background-color: #fff;
    border-radius: 8px;
    padding-top: 20px;
    .top-title{
      display: flex;
      margin-bottom: 20px;
      .item{
        width: 8px;
        height: 30px;
        background: #04849E;
      }
      .item-desc{
        width: 346px;
        height: 30px;
        padding-left: 10px;
        line-height: 30px;
        background: linear-gradient(90deg, rgba(219,251,255,0.62) 0%, rgba(238,253,255,0.00) 100%);
      }
    }
    .bottom-content{
      padding-left: 60px;
      margin-bottom: 10px;
      padding-right: 30px;
      font-size: 14px;
      line-height: 21px;
      .info-item{
        color: #333;
        margin-bottom: 20px;
        .info-desc{
          color: #999999;
        }
      }
      .rate-info{
        display: flex;
        align-items: center;
      }
      .record-box{
        width: 100%;
        word-wrap: break-word;
        word-break: break-all;
        white-space: pre-wrap;
        min-height: 128px !important;
        padding: 16px;
        border-radius: 12px;
        background: #F9F9F9;
        border: 1px dashed #B0B0B0;
        color: #3D3D3D;
      }
      .rate-box{
        padding: 16px;
        min-height: 74px;
        border-radius: 12px;
        background: #F9F9F9;
        border: 1px dashed #B0B0B0;
        margin-left: 70px;
        margin-bottom: 20px;
      }
    }
  }
}
:deep(.el-rate__icon){
  font-size: 24px;
}
.pic-box{
  display: flex;
  flex-wrap: wrap;
  clear: both;
  .pic-item{
    width: 33.3%;
    border-radius: 6px;
    margin-bottom: 20px;
  }
}
:deep(.el-rate--large ){
    height: 20px !important;
}
</style>
