<template>
  <el-row justify="start">
    <el-col :span="4" class="aside"> <Aside /> </el-col>
    <el-col :span="20">
      <el-row>
        <el-col :span="24" class="header"> <Navbar /> </el-col>
      </el-row>
      <el-row>
        <el-col :span="24" class="main">
          <router-view></router-view>
        </el-col>
      </el-row>
    </el-col>
  </el-row>
</template>
<script>
import Aside from "../components/Aside.vue";
import Navbar from "../components/Navbar.vue";
export default {
  name: "Home",
  components: {
    Aside,
    Navbar,
  },
};
</script>
<style scoped>
.header {
  background: red;
  height: 8vh;
}
</style>