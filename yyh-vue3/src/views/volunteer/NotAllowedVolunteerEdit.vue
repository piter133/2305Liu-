<template>
  <div class="app-container">
    <div class="add-content-box">
      <el-form
          class="add-form"
          ref="addForm"
          :rules="addFormRules"
          :model="form"
          label-width="80px"
          label-position="top"
        >
          <el-row :gutter="200">
            <el-col :span="8">
              <el-form-item
                label="姓名"
                prop="name"   
                required            
              >
                <el-input
                  v-model="form.name"
                  placeholder="请输入"
                  disabled
                />
              </el-form-item>
            </el-col>
            <el-col :span="8">
              <el-form-item
                label="性别"
                prop="sex"
                required
              >
              <el-select v-model="form.sex" placeholder="请选择" disabled>
                  <el-option
                     v-for="item in sexOptions"
                     :key="item.value"
                     :label="item.label"
                     :value="item.value"
                  />
               </el-select>
              </el-form-item>
            </el-col>
            <el-col :span="8">
              <el-form-item
                label="民族"
                prop="nation"
                required
              >
              <el-input
                  v-model="form.nation"
                  placeholder="请输入"
                  disabled
                />
              </el-form-item>
            </el-col>
          </el-row>
          <el-row :gutter="200">
            <el-col :span="8">
              <el-form-item
                label="年龄"
                prop="age" 
                required    
              >
                <el-input
                  v-model="form.age"
                  placeholder="请输入"
                  disabled
                />
              </el-form-item>
            </el-col>      
            <el-col :span="8">
              <el-form-item
                label="身份证号"
                prop="idCard"
                required
              >
              <el-input
                  v-model="form.idCard"
                  placeholder="请输入"
                  disabled
                />
              </el-form-item>
            </el-col>
            <el-col :span="8">
              <el-form-item
                label="手机号"
                prop="mobile"
                required
              >
              <el-input
                  v-model="form.mobile"
                  placeholder="请输入"
                  disabled
                />
              </el-form-item>
            </el-col>
          </el-row>
          <el-row :gutter="200">
            <el-col :span="16">
              <el-form-item
                label="家庭住址"
                prop="address" 
                required    
              >
                <el-input
                  v-model="form.address"
                  placeholder="请输入"
                  disabled
                />
              </el-form-item>
            </el-col> 
          </el-row>
          <el-row :gutter="200">            
            <el-col :span="8">
              <el-form-item
                label="送单时段"
                required
              >
             <div class="service-period" style="background:#f5f7fa">
              <el-form-item style="margin-top:0px !important;" prop="serviceStartHour">
              <el-time-select
                  v-model="form.serviceStartHour"
                  :max-time="form.serviceEndHour"
                  start="0:00"
                  step="01:00"
                  end="23:00"
                  style="width: 40%;"
                  disabled
                /> 
                </el-form-item>
                <span style="color: #CCCCCC;">—</span>
                <el-form-item style="margin-top:0px !important;" prop="serviceEndHour">
                <el-time-select
                  v-model="form.serviceEndHour"
                  :min-time="form.serviceStartHour"
                  start="0:00"
                  step="01:00"
                  end="23:00"
                  style="width: 40%;"
                  disabled
                />
              </el-form-item>
                <el-icon style="color: #CCCCCC;margin-right:10px"><Clock /></el-icon>
             </div>
              </el-form-item>
            </el-col>
          </el-row>
          <el-row :gutter="200">
            <el-col :span="8">
              <el-form-item
                label="是否愿意周末接单"
                prop="weekendsTakeOrders"
                required
              >
              <el-select v-model="form.weekendsTakeOrders" placeholder="请选择" disabled>
                  <el-option
                     v-for="item in statusOptions"
                     :key="item.value"
                     :label="item.label"
                     :value="item.value"
                  />
               </el-select>
              </el-form-item>
            </el-col>
            <el-col :span="8">
              <el-form-item
                label="是否持有健康证书"
                prop="certificateFlag" 
                required    
              >
              <el-select v-model="form.certificateFlag" placeholder="请选择" disabled>
                  <el-option
                     v-for="item in statusOptions"
                     :key="item.value"
                     :label="item.label"
                     :value="item.value"
                  />
               </el-select>
              </el-form-item>
            </el-col>
          </el-row>
          <!-- 有证书才出现 -->
          <el-row v-if="form.certificateFlag==1">
            <el-col>
              <el-form-item
                label="健康证书"
                required
                prop="fileList"
              >
              <div class="pic-box">
              <div class="pic-item" v-for="(item,index) in form.fileList" :key="index">
                <div class="img-item">
                  <el-image 
                  style="width: 300px; 
                  height: 168px;border-radius: 12px;"
                  :src="attachImageUrl(item)" 
                  />
                </div>              
              </div>          
            </div>
              </el-form-item>
            </el-col>
          </el-row>
          <el-row>
            <el-col>
              <el-form-item
                label="身份证照片"
                required
              >
              <div class="IDcard-box">
                <el-form-item class="id-item" prop="idCardFrontImage">
                    <img v-if="form.idCardFrontImage" :src="attachImageUrl(form.idCardFrontImage)" class="avatar" style="width:300px;height: 168px;"/>
                    <img v-else src="../../assets/images/IDcard-font.png" alt="" style="width:300px;" >
                </el-form-item>
                <el-form-item class="id-item" prop="idCardBackImage">
                    <img v-if="form.idCardBackImage" :src="attachImageUrl(form.idCardBackImage)" class="avatar" style="width:300px;height: 168px;"/>
                    <img v-else src="../../assets/images/IDcard-back.png" alt="" style="width:300px;" >
                </el-form-item>
                <el-form-item class="id-item" prop="idCardHolderImage">
                    <img v-if="form.idCardHolderImage" :src="attachImageUrl(form.idCardHolderImage)" class="avatar" style="width:300px;height: 168px;"/>
                    <img v-else src="../../assets/images/IDcard-hand.png" alt="" style="width:300px;" >
                </el-form-item>
              </div>
              </el-form-item>
            </el-col>
          </el-row>
        </el-form>
            <div class="service-content">
              <div class="service-desc">
              累计时长：
              <span class="service-info">{{ volunteerInfo.cumulativeDuration?volunteerInfo.cumulativeDuration:0 }} 小时</span>
            </div>  
            <div class="service-desc">
              累计接单：
              <span class="service-info">{{ volunteerInfo.cumulativeSingular?volunteerInfo.cumulativeSingular:0 }} 单</span>
            </div>  
            <div class="service-desc">
              星级：
              <span class="service-info">{{ volunteerInfo.star?volunteerInfo.star:0 }}</span>
            </div>  
            <div class="service-desc">
              投诉：
              <span class="service-info">{{ volunteerInfo.complaints?volunteerInfo.complaints:0 }}</span>
            </div>  
            </div>
    </div>
  </div>
</template>

<script setup name="notAllowedEdit">
import { onMounted, reactive, ref,getCurrentInstance,watch } from "vue";
import { useRouter, useRoute } from "vue-router";
import { typeService } from "@/api/basicManagement/service";
import { getServiceContent,getVolunteerDetail } from "@/api/volunteer";
const { proxy } = getCurrentInstance();
import selectCheckBox2 from "./selectCheckBox2.vue";
const router = useRouter();
const route = useRoute();

import { HttpManager } from "@/api/common";
//展示图片的方法
const attachImageUrl= (param) =>{
  if(param.indexOf("data:image")>=0){
    return param;
  }
  return HttpManager.attachImageUrl(param);
}
//在详情组件获取志愿者id
const volunteerId = route.query.volunteerId;
const sexOptions=ref([
  { value:1,label:'男' },
  { value:2,label:'女'}
])
const statusOptions=ref([
  { value:1,label:'是'},
  { value:0,label:'否' }
])
const form=reactive({
  name:'',
  sex:'',
  nation:'',//民族
  age:'',
  idCard:'',
  mobile:'',
  address:'',
  serviceStartHour:'',//服务开始时段
  serviceEndHour:'',//服务结束时段
  weekendsTakeOrders:'',//周末接单
  certificateFlag:'',//证书
  idCardFrontImage:'',
  idCardBackImage:'',
  idCardHolderImage:'',
  fileList:[]
})
const addFormRules = {
  name: [{ required: true, trigger: "blur", message: "请输入姓名" },{
							pattern: /^([\u4e00-\u9fa5]{2,10})$/,
							transform(value) {
								return String(value);
							},
							message: '请输入正确的姓名',
							trigger: 'blur'
						}],
  age: [{ required: true, trigger: "blur", message: "请输入年龄" },{
							pattern: /^(?:[1-9][0-9]?|1[01][0-9]|120)$/,//1-120
							transform(value) {
								return String(value);
							},
							message: '请输入正确的年龄',
							trigger: 'blur'
						}],
  sex: [{ required: true, trigger: "change", message: "请选择性别" }],
  idCard: [{ required: true, trigger: "blur", message: "请输入身份证号" },{
							pattern: /(^\d{15}$)|(^\d{18}$)|(^\d{17}(\d|X|x)$)/,
							transform(value) {
								return String(value);
							},
							message: '请输入正确的身份证号',
							trigger: 'blur'
						}],
  nation: [{ required: true, trigger: "blur", message: "请输入民族" }],
  address: [{ required: true, trigger: "blur", message: "请输入家庭住址" }],
  mobile: [{ required: true, trigger: "blur", message: "请输入手机号" },{
							pattern: /^0?(13[0-9]|14[0-9]|15[0-9]|16[0-9]|17[0-9]|18[0-9]|19[0-9])[0-9]{8}$/,
							transform(value) {
								return String(value);
							},
							message: '请输入正确的手机号码',
							trigger: 'blur'
						}],
  serviceTypeId: [{ required: true, trigger: "change", message: "请选择服务类型" }],
  serviceContentId: [{ required: true, trigger: ['change','blur'], message: "请选择服务内容" }],
  serviceStartHour: [{ required: true, trigger:"change", message: "请选择服务时段开始时间" }],
  serviceEndHour: [{ required: true, trigger: "change", message: "请选择服务时段结束时间" }],
  weekendsTakeOrders: [{ required: true, trigger:"change", message: "请选择是否愿意周末接单" }],
  certificateFlag: [{ required: true, trigger:"change", message: "请选择是否持有养老护理员职业技能证书" }],
  idCardFrontImage:[{ required: true, trigger: "change", message: "请上传身份证正面照片" }],
  idCardBackImage:[{ required: true, trigger: "change", message: "请上传身份证反面照片" }],
  idCardHolderImage:[{ required: true, trigger: "change", message: "请上传手持身份证照片" }],
  fileList:[{ required: true, trigger: "change", message: "请上传技能证书照片" }],
};
const typeOptions=ref([])
const renderFlag=ref(true)
const contentFlag=ref(true)

// 获取志愿者详情信息
const volunteerInfo=ref({})
const getInfo=()=>{
  getVolunteerDetail({volunteerId}).then(res=>{
    volunteerInfo.value=res.data
    form.name = volunteerInfo.value.name,
    form.sex = Number(volunteerInfo.value.sex),
    form.nation = volunteerInfo.value.nation,
    form.age = volunteerInfo.value.age,
    form.idCard = volunteerInfo.value.idCard,
    form.mobile = volunteerInfo.value.mobile,
    form.address = volunteerInfo.value.address,
    form.weekendsTakeOrders = volunteerInfo.value.weekendsTakeOrders,
    form.certificateFlag = Number(volunteerInfo.value.certificateFlag),
    form.idCardFrontImage = volunteerInfo.value.idCardFrontImage,
    form.idCardBackImage = volunteerInfo.value.idCardBackImage,
    form.idCardHolderImage = volunteerInfo.value.idCardHolderImage,
    form.fileList = volunteerInfo.value.certificateImage?volunteerInfo.value.certificateImage:[]
    getTypes()
  })
 
}
onMounted(()=>{//当组件加载时执行
  getInfo()
})
</script>

<style lang="scss" scoped>
.app-container{
  height: 100%;
  overflow-x: hidden;
  overflow-y: auto;
  .add-content-box{
    width: 100%;
    min-height: 100%;
    background: #fff;
    border-radius: 8px;
    padding: 30px;
  }
 
 
}
:deep(.el-select){
   width: 100%;
}
.service-period{
  display: flex;
  justify-content: space-around;
  width: 100%;
  height: 32px;
  line-height: 32px;
  border-radius: 4px;
  border: 1px solid #E5E5E5;

  :deep(.el-form-item__content){
    justify-content: center;
  }
  :deep(.el-input__wrapper){
    height: 25px;
    box-shadow: none;
    padding-left: 0px;
    margin-top: 2px;
    &:hover{
      box-shadow: none !important;
    }
    &.is-focus{
      box-shadow: none !important;
    }
  }
  :deep(.el-input__prefix-inner){
    display: none;
  }
  :deep(.el-input__suffix-inner){
    display: none;
  }
  :deep(.el-icon){
    margin-top: 8px;
  }
}
.IDcard-box{
  display: flex;
  width: 100%;
  .id-item{
    width: 33.3%;
  }

}
.pic-box{
  width: 100%;
  display: flex;
  flex-wrap: wrap;
  clear: both;
  .pic-item{
    width: 33.3%;
    border-radius: 6px;
    margin-bottom: 20px;
    .img-item{
      width: 300px; 
      height: 168px;
      border-radius:12px;
    }
   
  }
}
.btns{
  padding-bottom:20px;
  margin-top: 30px;
  .submit-btn{
   background: #04849E;
   border: 1px solid #04849E;
   color: #FFFFFF;
   margin-right: 10px;
}
}
.service-content{
  display: flex;
  justify-content: space-between;
  .service-desc{
    font-size: 14px;
    color: #333333;
    .service-info{
      color: #666;
    }
  }
}
</style>
