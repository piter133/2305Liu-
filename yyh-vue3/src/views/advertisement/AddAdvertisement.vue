<template>
  <div class="app-container">
     <div class="form-box">
        <el-form
         class="add-form"
         ref="addForm"
         :model="formData"
         :rules="rules"
         label-width="80px"
         label-position="top"
       >
           <el-row :gutter="50">
             <el-col :span="6">
               <el-form-item
                 label="商家标题"
                 prop="title"
               >
               <el-input
                 v-model="formData.title"
                 placeholder="请输入"
                 maxlength="10"
                 show-word-limit
               />
               <div class="tips">不超过10个中文字符</div>
               </el-form-item>
             </el-col>
           </el-row>
           <el-row :gutter="50">
             <el-col :span="12">
               <el-form-item
                 label="主打商品"
                 prop="image"
               >
                <!-- <el-upload
                    accept="image/jpg,image/jpeg,image/png"
                    action="#"
                    :on-change="(file, fileList) => {handleChange(file, fileList)}"
                    :show-file-list="false"
                    :auto-upload="false"
                  >
                  <img v-if="formData.image" :src="formData.image" class="avatar" style="width:480px;height: 270px;"/>
                  <div v-else class="default-upload">
                    <img src="../../../assets/images/default-upload.png" alt="" style="width:56px;height: 54px;" >
                  </div>
                </el-upload> -->
                <el-upload
                    accept="image/jpg,image/jpeg,image/png"
                    :action="uploadUrl()" :show-file-list="false" :on-success="(response, file, fileList) => {handleAvatarSuccess(response,file, fileList, 'small')}" :before-upload="beforeAvatarUpload"

                  >
                  <img v-if="formData.image" :src="attachImageUrl(formData.image)" class="avatar" style="width:480px;height: 270px;"/>
                  <div v-else class="default-upload-small">
                    <img src="../../assets/images/default-upload.png" alt="" style="width:56px;height: 54px;" >
                  </div>
                </el-upload>
                <div class="tips">图片大小限10M以内，建议上传图片尺寸比例16:9</div>
               </el-form-item>
             </el-col>
           </el-row>
           <el-row :gutter="50">
             <el-col :span="6">
               <el-form-item
                 label="投放页面"
                 prop="page"
               >
               <el-select v-model="formData.page" class="m-2" placeholder="请选择" clearable>
                   <el-option
                     v-for="item in typeOptions"
                     :key="item.value"
                     :label="item.label"
                     :value="item.value"
                   />
               </el-select>
               </el-form-item>
             </el-col>
           </el-row>
         </el-form>
         <div>
           <el-button type="primary" class="save-btn" @click="submitForm" :loading="loading">确 定</el-button>
           <el-button @click="cancel" class="cancel-btn">取 消</el-button>
         </div>
     </div>
  </div>
</template>

<script setup name="AdvertisementAdd">
// ... existing code ...
import { addAdvertisement } from "@/api/basicManagement/advertisement";
// import { uploadImage } from "@/api/system/user";
import { ref, reactive, getCurrentInstance, onMounted, watch} from "vue";
import { useRoute, useRouter } from "vue-router";
import { HttpManager } from "@/api/common";
import { ElMessage } from 'element-plus';
import { useStore } from 'vuex';
// ... existing code ...

// ... existing code ...
const route = useRoute();
const router = useRouter();
const { proxy } = getCurrentInstance();
const store = useStore();

const formData = reactive({
 title: '',
 image: '',
 page: ''
})
const loading = ref(false)

const rules = {
 title: [{ required: true, trigger: "blur", message: "请输入商品标题" }],
 image: [{ required: true, trigger: "change", message: "请上传主打商品" }],
 page: [{ required: true, trigger: "change", message: "请选择投放页面" }]
};

const typeOptions = reactive([
 {label: 'banner', value: 1},
 {label: 'border', value: 2}
])


//与上传图片相关代码
 const uploadTypes = ref(["jpg", "jpeg", "png", "gif"]);
//上传图片接口
const uploadUrl=() =>{
  return HttpManager.uploadUrl+"?moduleName=advertisement";
}
//展示图片的方法
const attachImageUrl= (url) =>{
  return HttpManager.attachImageUrl(url);
}
//上传图片之前的方法

const beforeAvatarUpload= (file) =>{
      const ltCode = 2;
      const isLt10M = file.size / 1024 / 1024;
      const isExistFileType = uploadTypes.value.includes(file.type.replace(/image\//, ""));

      if (isLt10M > ltCode || isLt10M <= 0) {
        ElMessage({ message: `图片大小范围是 0~${ltCode}MB!`, type: 'warning' });
        return false;
      }
      if (!isExistFileType) {
        ElMessage({ message: `图片只支持 ${uploadTypes.value.join("、")} 格式!`, type: 'warning' });
        return false;
      }

      return true;
    }

    // 图片上传成功
    const handleAvatarSuccess=(response, file,fileList,type)=> {
      console.log("response.data@@",response.data);

      if (response.code===200) {
         formData.image = response.data;
      } else {
        ElMessage({ message: '图片上传失败', type: 'error' });
      }
    }



// 上传图片格式和大小校验
// const handleChange = (file, fileList) => {
//   // 拿到文件后缀名
//   const fileType = file.name.substring(file.name.lastIndexOf('.') + 1)
//   const isJpg = fileType === 'jpg'
//   const isPng = fileType === 'png'
//   const isJpeg = fileType === 'jpeg'
//   if (!isJpg && !isPng && !isJpeg) {
//     proxy.$modal.msgWarning("上传图片格式错误");
//     return false
//   } else if (file.size / 1024 / 1024 > 10) {
//     proxy.$modal.msgWarning("图片大小限10M以内");
//     return false
//   } else {
//     proxy.$refs["addForm"].clearValidate('image')
//     const obj = new FormData();
//     obj.append("file", file.raw);
//     // 上传图片接口
//     uploadImage(obj).then((res) => {
//       if (res.code == 200) {
//         formData.image = res.data.url;
//       }
//     })
//   }
// }

// 保存
const submitForm = () => {
 proxy.$refs.addForm.validate(valid => {
   if (valid) {
    loading.value = true
      const param = {
        "title": formData.title, 
        "launchPage": formData.page, 
        "picture": formData.image, 
        "sequence": "", 
        "status": "0", 
        "createUserId": store.getters?.getCurrentInstance?.id || 1, //登陆者的用户ID，如果获取不到则使用默认值1
      }
      addAdvertisement(param).then(res => {
        if (res.code == 200) {
          //proxy.$modal.msgSuccess("新增成功");
          ElMessage.success(res.msg);
          router.push({ path: "/advertisement" });
          loading.value = false;

        } else {
          //proxy.$modal.msgWarning("新增失败");
          ElMessage.error(res.msg);
          loading.value = false;
        }
      }).catch(() => {
        loading.value = false;
      });
   }
 })
};

// 取消
const cancel = () => {
 router.push({ path: "/advertisement" });
};
</script>

<style lang="scss" scoped>
.app-container{
 width: 100%;
 height: 100%;
 border-radius: 8px;
 padding: 20px;
 .form-box{
   width: 100%;
   height: 100%;
   border-radius: 8px;
   padding: 20px;
   background: #FFFFFF;
   overflow-x: hidden;
   overflow-y: auto;
 }
 .tips{
   font-size: 12px;
   color: #999999;
   height: 24px;
   line-height: 32px;
   width: 100%;
 }
 :deep(.el-select){
   width: 100%;
   // margin-right: 50px;
 }
 .save-btn{
     background: #04849E;
     box-sizing: border-box;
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
  .default-upload{
    width:480px;
    height: 270px;
    border-radius: 8px;
    background: #F2F8F9;
    box-sizing: border-box;
    border: 1px dashed #33A8BF;
    display: flex;
    justify-content: center;
    align-items: center;
  }
}
</style>
