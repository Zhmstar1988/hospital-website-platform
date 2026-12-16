<template>
  <el-form :model="form" @submit.prevent="login" style="max-width:400px">
    <el-form-item label="账号"><el-input v-model="form.username" /></el-form-item>
    <el-form-item label="密码"><el-input v-model="form.password" type="password" /></el-form-item>
    <el-button type="primary" @click="login">登录</el-button>
  </el-form>
</template>
<script setup lang="ts">
import { ref } from 'vue'
const form = ref({ username: '', password: '' })
function login() { /* axios.post('/api/auth/login').then(...) */ }
</script>
