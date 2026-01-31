<template>
  <div class="login">
    <div class="card">
      <img src="@/assets/images/外卖.webp" fit="fill" class="image" />
      <el-form
        ref="loginRef"
        :model="loginForm"
        :rules="loginRules"
        class="login-form"
        label-position="top"
      >
        <h3 class="title">食时达外卖平台</h3>
        <img src="@/assets/images/line.png" fit="fill" class="line" />
        <h6 class="title title-bottom">后台管理系统</h6>
        <el-form-item prop="username" label="账号">
          <el-input
            v-model="loginForm.username"
            size="large"
            placeholder="请输入账号"
          >
            <template #prefix
              ><el-icon><User /></el-icon
            ></template>
          </el-input>
        </el-form-item>
        <el-form-item prop="password" label="密码">
          <el-input
            v-model="loginForm.password"
            type="password"
            show-password
            size="large"
            placeholder="请输入密码"
            autocomplete="new-password"
          >
            <template #prefix
              ><el-icon><View /></el-icon></template>
          </el-input>
        </el-form-item>
        <div class="forgetPassword">
          <span>忘记密码？</span>
        </div>
        <!-- 省略代码 -->
        <el-form-item style="width: 100%; margin-bottom: 10px">
          <el-button
            :loading="loading"
            size="large"
            type="primary"
            style="width: 100%"
            class="loginBtn"
            @click.prevent="handleLogin"
          >
            <span v-if="!loading">登 录</span>
            <span v-else>登 录 中...</span>
          </el-button>
        </el-form-item>
        <div class="privacy-box">
          <el-checkbox
            v-model="loginForm.check"
            class="check"
            style="margin: 0px 0px 25px 0px"
            >我已阅读并同意</el-checkbox
          ><span class="privacy">《用户协议与隐私政策》</span>
        </div>
      </el-form>
    </div>
    <div class="footer">
      <div class="copyright">
        <p>版权所有 © 2023 刘式科技集团有限公司</p>
        <p class="security-info">
          <a
            href="http://www.beian.gov.cn/portal/registerSystemInfo?recordcode=21029602000700"
            target="_blank"
            ><img
              src="https://www.neusoft.com/cn//upload/images/20190730/1564465665221.png"
              style="float: left; margin-right: 5px"
            />辽公网安备 21029602000700号
          </a>
          <a href="http://beian.miit.gov.cn/" target="_blank"
            >辽ICP备19003275号</a
          >
        </p>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ElNotification, ElMessage } from "element-plus";
import { reactive, ref } from "vue";
import { useRouter } from "vue-router";
import { useStore } from "vuex";
// import { HttpManager } from "@/api/index";
import { adminLogin } from "@/api/basicManagement/user.js";
const store = useStore();
const router = useRouter();
const loading = ref(false);
const loginForm = ref({
  username: "root",
  password: "123",
  check: false,
});

const loginRules = {
  username: [{ required: true, trigger: "blur", message: "请输入您的账号" }],
  password: [{ required: true, trigger: "blur", message: "请输入您的密码" }],
};


const handleLogin = async () => {
  if (loginForm.value.check) {
    adminLogin({username:loginForm.value.username,password:loginForm.value.password}).then(result => {
      ElNotification({
        title: "登录成功",
        message: result.data.msg,
        type: "success",
      });
      store.commit("login", result.data);
      //将登录成功的用户用户信息放入sessionStorage中
      sessionStorage.setItem("user", JSON.stringify(result.data));
      router.push({
        path: "/advertisement",
      });
    });
  } else {
    ElMessage("请确认是否阅读《用户协议与隐私政策》！");
  }
}


// store.commit("login", {
      //   username: loginForm.value.username,
      //   type: 3,
      // });
       //store.commit("login",result.data);
      //跳转到首页

//      ElNotification({
//         title: "登录成功",
//         message: "欢迎使用健康颐养平台后台管理系统",
//         type: "success",
//       });
//       store.commit("login", {
//         username: loginForm.value.username,
//         type: 3,
//       });
//       //跳转到首页
//       router.push({
//         path: "/home",
//       });

</script>

<style scoped>
.login {
  display: flex;
  justify-content: center;
  align-items: center;
  height: 100%;
  background-image: url("../assets/images/login-background.jpg");
  background-size: cover;
}
.card {
  width: 1012px;
  height: 600px;
  display: flex;
  z-index: 999;
}
.image {
  height: 100%;
  width: 506px;
}
:deep(.el-form-item__label) {
  font-size: 14px;
  color: #5d5d5d;
}
:deep(.el-checkbox__label) {
  color: #5d5d5d;
}
.login-code {
  width: 33%;
  height: 42px;
  float: right;
}
.login-code img {
  cursor: pointer;
  vertical-align: middle;
}
.login-code-img {
  height: 42px;
  padding-left: 12px;
}
.login-form {
  border-radius: 6px;
  background: #ffffff;
  width: 506px;
  padding: 50px 60px 0;
}
.login-form .el-input {
  height: 42px;
}
.login-form .el-input input {
  height: 42px;
}
.login-form .input-icon {
  height: 18px;
  width: 18px;
  margin-left: 0px;
}
.login-form :deep(.el-icon) {
  height: 18px;
  width: 18px;
}
.login-form :deep(.el-icon) svg {
  height: 18px;
  width: 18px;
}
.login-form .title {
  margin: 0px auto;
  color: #3d3d3d;
  font-weight: 700;
  font-size: 24px;
}
.login-form .title-bottom {
  margin-bottom: 34px;
  color: #3d3d3d;
  font-size: 20px;
}
.login-form .line {
  margin: 10px 0;
  height: 6px;
}
.login-form .forgetPassword {
  font-size: 14px;
  margin: -16px 0px 25px 0px;
  text-align: right;
  color: #04849e;
}
.login-form .forgetPassword span {
  cursor: pointer;
}
.login-form .privacy-box {
  display: flex;
  align-items: center;
}
.login-form .privacy-box :deep(.el-checkbox) {
  margin: 0 !important;
}
.login-form .privacy-box .check {
  font-size: 14px;
  cursor: pointer;
}
.login-form .privacy-box .privacy {
  font-size: 14px;
  color: #04849e;
  cursor: pointer;
}
.login-form .loginBtn {
  background: linear-gradient(90deg, #0ec0dc 0%, #7ae6f6 98%);
  border: none;
  height: 46px;
  font-size: 18px;
}
.login-form :deep(.el-form-item--default) {
  margin-bottom: 36px;
}
:deep(.el-input-group__append) {
  background-color: #fff !important;
  box-shadow: none;
  padding: 0 !important;
}
:deep(.el-form-item__label:before) {
  content: "" !important;
}
:deep(.el-checkbox__input.is-checked + .el-checkbox__label) {
  color: #04849e !important;
}
.footer {
  position: absolute;
  bottom: 0;
}
.footer .copyright {
  width: 100%;
  text-align: center;
  line-height: 22px;
  color: #999;
  padding-bottom: 18px;
  letter-spacing: 0.1em;
  font-size: 12px;
}
.footer .copyright p {
  margin: 0 10px;
}
</style>
