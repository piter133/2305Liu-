<template>
  <div class="app-container">
    <div class="add-content-box">
      <el-form
          class="add-form"
          ref="addForm"
          :model="form"
          :rules="addFormRules"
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
                />
              </el-form-item>
            </el-col>
            <el-col :span="8">
              <el-form-item
                label="年龄"
                prop="age"
                required
              >
              <el-input
                  v-model="form.age"
                  placeholder="请输入"
                />
              </el-form-item>
            </el-col>
            <el-col :span="8">
              <el-form-item
                label="性别"
                prop="sex"
                required
              >
              <el-select v-model="form.sex" placeholder="请选择">
                  <el-option
                     v-for="item in sexOptions"
                     :key="item.value"
                     :label="item.label"
                     :value="item.value"
                  />
               </el-select>
              </el-form-item>
            </el-col>
            
          </el-row>
          <el-row :gutter="200">
            <el-col :span="8">
              <el-form-item
                label="居住小区"
                prop="residentialQuarter"
                required
              >
              <el-input
                  v-model="form.residentialQuarter"
                  placeholder="请输入"
                />
              </el-form-item>
            </el-col>
          </el-row>
          <el-row :gutter="200">
            <el-col :span="16">
              <el-form-item
                label="居住地址"
                prop="residentialAddress" 
                required    
              >
                <el-input
                  v-model="form.residentialAddress"
                  placeholder="请输入"
                />
              </el-form-item>
            </el-col>
          </el-row>
          <el-row :gutter="200">
            <el-col :span="8">
              <el-form-item
                label="联系电话"
                prop="phone"
                required
              >
              <el-input
                  v-model="form.phone"
                  placeholder="请输入"
                />
              </el-form-item>
            </el-col>
          </el-row>
        </el-form>
        <div class="btns">
        <el-button class="submit-btn" @click="submitForm" :loading="loading">确定</el-button>
        <el-button @click="handleCancel" class="cancel-btn">取消</el-button>
      </div>
    </div>
  </div>
</template>

<script setup name="ArchiveAdd">
import { addArchive } from "@/api/fileManage";
import { reactive, ref, getCurrentInstance } from "vue";
import { useRouter } from "vue-router";
const { proxy } = getCurrentInstance();
const router = useRouter();

const form=reactive({
  name:'',
  age:'',
  sex:'',
  IDNumber:'',
  residentialQuarter:'',//居住小区
  neighborhoodId:'', //小区ID
  residentialStatus:'',//居住状态
  residentialAddress:'',//居住地址
  selfCare:'',//自理情况
  phone:'',//联系电话
  allergicDrugs:'',//过敏药物
  pastMedicalHistory:'',//既往病史
  medicalInsurance:'',//医疗保险
  maritalStatus:''//婚姻状况
}) 

const loading = ref(false)
// 校验规则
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
  IDNumber: [{ required: true, trigger: "blur", message: "请输入身份证号" },{
							pattern: /(^\d{15}$)|(^\d{18}$)|(^\d{17}(\d|X|x)$)/,
							transform(value) {
								return String(value);
							},
							message: '请输入正确的身份证号',
							trigger: 'blur'
						}],
  residentialQuarter: [{ required: true, trigger: "blur", message: "请输入居住小区" },
                       { max:100, trigger: "blur", message: "不超过100个字符" }],
  residentialStatus: [{ required: true, trigger: "change", message: "请选择居住状态" }],
  residentialAddress: [{ required: true, trigger: "blur", message: "请输入居住地址" },
                       { max:100, trigger: "blur", message: "不超过100个字符" }],
  selfCare: [{ required: true, trigger: "change", message: "请选择自理情况" }],
  phone: [{ required: true, trigger: "blur", message: "请输入联系电话" },{
							pattern: /^0?(13[0-9]|14[0-9]|15[0-9]|16[0-9]|17[0-9]|18[0-9]|19[0-9])[0-9]{8}$/,
							transform(value) {
								return String(value);
							},
							message: '请输入正确的手机号码',
							trigger: 'blur'
						}],
  allergicDrugs: [{ required: true, trigger: "blur", message: "请输入过敏药物" },
                  { max:100, trigger: "blur", message: "不超过100个字符" }],
  pastMedicalHistory: [{ required: true, trigger: "blur", message: "请输入既往病史" },
                       { max:100, trigger: "blur", message: "不超过100个字符" }],
  medicalInsurance: [{ required: true, trigger: "change", message: "请选择医疗保险" }],
  maritalStatus: [{ required: true, trigger: "change", message: "请选择婚姻状况" }]
};

//性别
const sexOptions=ref([
  { value:1,label:'男' },
  { value:2,label:'女'}
])

//居住状态
const residentialStatusOptions = reactive([
  {label: '独居', value: 1},
  {label: '子女合住', value: 2},
  {label: '配偶合住', value: 3},
  {label: '其他', value: 4}
])

//自理情况
const selfCareOptions = reactive([
  {label: '能自理', value: 1},
  {label: '不能自理', value: 2}
])

//医疗保险
const medicalInsuranceOptions = reactive([
  {label: '无', value: 0},
  {label: '有', value: 1}
])

//婚姻状况
const maritalStatusOptions = reactive([
  {label: '未婚', value: 1},
  {label: '已婚', value: 2},
  {label: '离婚', value: 3},
  {label: '丧偶', value: 4}
])


//取消
const handleCancel=()=>{
   router.push({path:'/fileManage'})
}

// 保存
const submitForm = () => {
  proxy.$refs.addForm.validate(valid => {
    if (valid) {
      loading.value=true
      const param = {
          "name":form.name, //姓名
          "sex":form.sex, //性别（1男 2女）
          "age":form.age, //年龄
          "idCard":form.IDNumber, //身份证号
          "mobile":form.phone,//联系电话
          "neighborhood":form.residentialQuarter,//小区名称
          "neighborhoodId":form.neighborhoodId, //小区ID
          "address":form.residentialAddress,//居住地址
          "residentialStatus":form.residentialStatus,//居住状态（1独居 2子女合住 3配合合住 4其他）
          "selfCareSituation":form.selfCare,//自理情况（1能自理 2需看护）
          "allergicDrugs":form.allergicDrugs,//过敏药物
          "pastMedicalHistory":form.pastMedicalHistory,//既往病史
          "medicalInsurance":form.medicalInsurance,//是否有医疗保险（1有 0无）
          "maritalStatus":form.maritalStatus//婚姻状况（1未婚、2已婚、3离婚、4丧偶）
      }
      addArchive(param).then(res => {
        if (res.code == 200) {
          proxy.$modal.msgSuccess("新增成功");
          router.push({ path: "/fileManage" });
          loading.value = false;
        } else {
          proxy.$modal.msgWarning("新增失败");
          loading.value = false;
        }
      }).catch(() => {
        loading.value = false;
      });
    }
  })
};
</script>

<style lang="scss" scoped>
.app-container{
  height: 100%;
  overflow-x: hidden;
  .add-content-box{
    width: 100%;
    height: 100%;
    background: #fff;
    border-radius: 8px;
    padding: 30px;
  }
 
 
}
:deep(.el-select){
   width: 100%;
}
.btns{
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

</style>
