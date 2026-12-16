<template>
  <el-config-provider>
    <el-container class="app">
      <el-header><h2>🏥 医院网站 - 用户端</h2></el-header>
      <el-main><router-view /></el-main>
    </el-container>
  </el-config-provider>
</template>
<script setup lang="ts">
</script>
<style>.app { font-family: sans-serif; }</style>
