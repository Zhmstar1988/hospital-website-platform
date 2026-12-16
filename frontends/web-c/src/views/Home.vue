<template>
  <div class="home">
    <h1>欢迎来到医院网站</h1>
    <el-card shadow="hover">
      <template #header>🏥 医院简介</template>
      <p>点击登录后可预约挂号、查看处方和支付。</p>
      <el-button type="primary" @click="router.push('/login')">去登录</el-button>
    </el-card>
  </div>
</template>
<script setup lang="ts">
import { useRouter } from 'vue-router'
const router = useRouter()
</script>
