<template>
  <el-row class="navbar">
    <el-col :span="8">
      <div class="title">食时达外卖平台（星海大观社区）后台管理系统</div>
    </el-col>
    <el-col :span="8" :offset="8">
      <div class="right-menu">
        <div class="avatar-container">
          <el-dropdown
            @command="handleCommand"
            class="right-menu-item hover-effect"
            trigger="click"
          >
            <div class="avatar-wrapper">
              <div class="right">
                <img src="@/assets/images/avatar.png" class="user-avatar" />
                <span>{{ username }}</span>
              </div>
            </div>
            <template #dropdown>
              <el-dropdown-menu>
                <el-dropdown-item divided command="logout">
                  <span>退出登录</span>
                </el-dropdown-item>
              </el-dropdown-menu>
            </template>
          </el-dropdown>
        </div>
      </div>
    </el-col>
  </el-row>
</template>

<script setup>
import { ElMessageBox } from "element-plus";
import { ref } from "vue";
import { useRouter } from "vue-router";
const router = useRouter();
import { useStore } from "vuex";
const store = useStore();
let username = ref("");
username.value = store.getters.getUsername;
let handleCommand = (command) => {
  switch (command) {
    case "logout":
      logout();
      break;
    default:
      break;
  }
};
// 退出登录
let logout = () => {
  ElMessageBox.confirm("确定注销并退出系统吗？", "提示", {
    confirmButtonText: "确定",
    cancelButtonText: "取消",
    type: "warning",
  }).then(() => {
    store.commit("logout");
    router.push({
      path: "/",
    });
  });
};
</script>

<style lang='scss' scoped>
.navbar {
  height: 64px;
  overflow: hidden;
  position: relative;
  background: #fff;
  box-shadow: 0 1px 4px rgba(0, 21, 41, 0.08);
  .title {
    font-size: 20px;
    position: absolute;
    top: 20px;
  }
  .right-menu {
    float: right;
    height: 100%;
    line-height: 64px;
    display: flex;
    &:focus {
      outline: none;
    }
    .right-menu-item {
      display: inline-block;
      padding: 10px 8px;
      height: 100%;
      font-size: 18px;
      color: #5a5e66;
      vertical-align: text-bottom;
      &.hover-effect {
        cursor: pointer;
        transition: background 0.3s;

        &:hover {
          background: rgba(0, 0, 0, 0.025);
        }
      }
      .right {
        display: flex;
        align-items: center;
        span {
          margin-left: 10px;
          font-size: 14px;
        }
      }
    }
    .avatar-container {
      margin-right: 20px;
      .avatar-wrapper {
        position: relative;
        .user-avatar {
          cursor: pointer;
          width: 40px;
          height: 40px;
          border-radius: 10px;
        }
        i {
          cursor: pointer;
          position: absolute;
          right: -20px;
          top: 25px;
          font-size: 12px;
        }
      }
    }
  }
}
</style>
