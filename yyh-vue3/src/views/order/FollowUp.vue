<template>
  <div class="app-container">
    <div class="content">
      <!-- 基本信息 -->
      <div class="base-content" v-if="showBase">
        <div class="top-title" >
        <div class="item"></div>
        <div class="item-desc">基本信息</div>
      </div>
      <div class="bottom-content">
          <el-row :gutter="20">
            <el-col :span="6"> 
              <div class="info-item">
                <span class="info-desc">联系人：</span>{{ orderInfoDetail.serviceObjectName }}
              </div>
            </el-col>
            <el-col :span="6"> 
              <div class="info-item">
                <span class="info-desc">联系电话：</span>{{ orderInfoDetail.serviceObjectMobile }}
              </div>
            </el-col>
            <el-col :span="6"> 
              <div class="info-item">
                <span class="info-desc">送达时间：</span>{{ orderInfoDetail.serviceStartTime }}
              </div>
            </el-col>
            <el-col :span="6"> 
              <div class="info-item">
                <span class="info-desc">外卖员姓名：</span>{{ orderInfoDetail.volunteerName }}
              </div>
            </el-col>
          </el-row>
      </div>
      <!-- 展示订单详细信息 -->
        <div class="look-detail" @click="showBase=false">
           查看订单详情 
          <el-icon style="margin-left: 10px;"><ArrowDown /></el-icon>
        </div>
      </div>
      <!-- 详细信息 -->
     <div class="detail-content" v-else>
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
          <el-col :span="10">
            <div class="info-item">
              <span class="info-desc">联系电话：</span>{{ orderInfoDetail.serviceObjectMobile }}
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
              <span class="info-desc">签到时间：</span>{{ orderInfoDetail.signInTime }}
            </div>
          </el-col>
          <el-col :span="10">
            <div class="info-item">
              <span class="info-desc">签退时间：</span>{{ orderInfoDetail.signOutTime }}
            </div>
          </el-col>
        </el-row>
        <div class="info-item">
            <span class="info-desc">服务照片：</span>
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
       <!-- 展示订单基本信息 -->
      <div class="look-detail" @click="showBase=true">
         查看订单详情 
        <el-icon style="margin-left: 10px;"><ArrowUp /></el-icon>
      </div>
     </div>
     
      <div class="top-title">
        <div class="item"></div>
        <div class="item-desc">回访记录</div>
      </div>
      <div class="bottom-content">
        <div class="record-box">
          <el-input
              v-model="recordText" 
              type="textarea"
              :autosize="{ minRows: 4,maxRows: 4 }"
              placeholder="请输入"
              maxlength="1000"
              show-word-limit
            />
        </div>
      </div>
      <div class="btns">
        <el-button class="submit-btn" @click="submitRecords" :loading="loading">保存</el-button>
        <el-button @click="handleCancel" class="cancel-btn">取消</el-button>
      </div>
    </div>
    </div>
    
</template>

<script setup name="followUp">
import { getOrderDetail,followUp } from "@/api/order";
import { getCurrentInstance,onMounted,ref,reactive } from "vue";
import { useRoute, useRouter } from "vue-router";

const { proxy } = getCurrentInstance();
const showBase=ref(true)
const recordText=ref('')
const loading = ref(false)
// 点击取消 跳转至列表页面
function handleCancel(){
  router.push({ path: "/order" });
}
const route = useRoute();
const router = useRouter();
const rateVal=ref(0)
// 接收列表页面传递过来的订单id
const orderId = route.query.orderId;
const orderInfoDetail=ref({})
//获取订单详情数据
const getDetail=()=>{
  let data={oid:orderId}
  getOrderDetail(data).then(res => {
    orderInfoDetail.value=res.data
    rateVal.value=orderInfoDetail.value.orderServiceEvaluate?orderInfoDetail.value.orderServiceEvaluate.level:0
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
// 提交回访记录
const submitRecords=()=>{
  if(recordText.value==''){
    proxy.$modal.msgWarning("请填写回访记录");
  }else{
    loading.value = true
    let data={  
        "id": orderId, //订单ID
        "revisitRecord": recordText.value, //回访记录
        "revisitStatus": "1", //回访状态   
    }
    followUp(data).then(res=>{
      if(res.code==200){
        proxy.$modal.msgSuccess("回访记录填写成功");
        router.push({ path: "/order"});
        loading.value = false;
      }else{
        proxy.$modal.msgWarning(res.msg);
        loading.value = false;
      }
    }).catch(() => {
        loading.value = false;
     });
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
        // width: 100%;
        height: 128px;
        padding: 16px;
        border-radius: 12px;
        background: #F9F9F9;
        border: 1px dashed #B0B0B0;
        color: #3D3D3D;
        margin-left: -30px;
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
.look-detail{
  display:flex;
  align-items: center;
  justify-content: center;
  font-size: 14px;
  color: #04849E;
  margin: 0 30px 20px;
  height: 36px;
  border-radius: 4px;
  background: #F2F8F9;
  border: 1px solid rgba(4, 132, 158, 0.36);
  cursor: pointer;
}
.btns{
  margin-left: 30px;
  padding-bottom:20px;
  margin-top: 30px;
  .el-button{
    width: 72px;
    height:36px;
  }
  .submit-btn{
   background: #04849E;
   border: 1px solid #04849E;
   color: #FFFFFF;
   margin-right: 10px;
}
.cancel-btn{
    &:hover{
      background: rgba(4, 132, 158, 0.1);
      border: 1px solid #04849E;
      color: #04849E;
    }
  }
}
:deep(.el-textarea__inner){
  resize: none;
  box-shadow: none;
  background-color: transparent;
}
:deep(.el-input__count){
  background-color: transparent !important;
  bottom: -15px !important;
}
:deep(.el-rate--large ){
    height: 20px !important;
}

</style>
