<!--
 * @Author: yingzi
 * @Date: 2025-06-02 15:54:24
 * @LastEditors: yingzi
 * @LastEditTime: 2025-08-23 17:51:57
 * @Description: 请填写简介
-->
<template>
  <div class="has-logo" style="background: #fff">
    <div class="sidebar-logo-container" style="background: #fff">
      <router-link href="" class="sidebar-logo-link">
        <img :src="logo" class="sidebar-logo" />
      </router-link>
    </div>
    <el-menu
      default-active="1"
      background-color="#ffffff"
      text-color="rgba(0, 0, 0, 0.7)"
      active-text-color="#000"
      mode="vertical"
      :default-openeds="['1']"
      router
    >
      <el-sub-menu index="1">
        <template #title>
          <el-icon><HomeFilled /></el-icon>
          <span class="menu-title"> 基础管理 </span>
        </template>
        <el-menu-item-group>
          <el-menu-item class="nest-menu" index="/Volunteer">外卖员管理</el-menu-item>
          <el-menu-item class="nest-menu" index="/advertisement">商铺管理</el-menu-item>
          <el-menu-item class="nest-menu" index="/user">站长管理</el-menu-item>
          <el-menu-item class="nest-menu" index="/jurisdiction">辖区管理</el-menu-item>
        </el-menu-item-group>
      </el-sub-menu>
      <el-menu-item index="/order">
        <el-icon><Histogram /></el-icon>
        <span class="menu-title">
          订单管理
        </span>
      </el-menu-item>
      <el-menu-item index="/fileManage">
        <el-icon><Promotion /></el-icon>
        <span class="menu-title">
          用户管理
        </span>
      </el-menu-item>
    </el-menu>
  </div>
</template>

<script setup>
import logo from "@/assets/logo/logo.png";
</script>

<style  lang="scss" scoped>
.sidebar-logo-container {
  position: relative;
  width: 40px;
  height: 64px;
  line-height: 64px;
  background: #2b2f3a;
  text-align: center;
  overflow: hidden;
  margin-left: 20px;

  & .sidebar-logo-link {
    height: 100%;
    width: 100%;

    & .sidebar-logo {
      width: 40px;
      height: 40px;
      vertical-align: middle;
      margin-right: 10px;
    }
  }
}
</style>