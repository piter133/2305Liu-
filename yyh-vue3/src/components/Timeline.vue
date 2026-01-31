<template>
  <el-timeline>
    <el-timeline-item :timestamp="item.date" placement="top" v-for="item in eventList"
    :key="item.id">
      <el-card>
        <h4>{{item.title}}</h4>
        <p>{{item.desc}}</p>
      </el-card>
    </el-timeline-item>
  </el-timeline>
</template>
<script setup>
import {inject} from 'vue'
//注入上层组件提供的数据，需使用 inject() 函数
const eventList=inject('eventList')
</script>
<style>
</style>