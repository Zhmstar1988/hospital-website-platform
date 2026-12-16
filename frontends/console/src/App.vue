<template>
  <a-config-provider>
    <a-layout style="min-height:100vh">
      <a-layout-sider collapsible><h3 style="color:#fff;padding:10px">🏥 管理后台</h3>
        <a-menu theme="dark" mode="inline" :selected-keys="['dashboard']">
          <a-menu-item key="dashboard"><router-link to="/">Dashboard</router-link></a-menu-item>
          <a-menu-item key="yonghu"><router-link to="/yonghu">用户管理</router-link></a-menu-item>
          <a-menu-item key="yishi"><router-link to="/yishi">医师管理</router-link></a-menu-item>
          <a-menu-item key="yaokuxinxi"><router-link to="/yaokuxinxi">药品管理</router-link></a-menu-item>
          <a-menu-item key="prescription"><router-link to="/prescription">处方管理</router-link></a-menu-item>
          <a-menu-item key="payment"><router-link to="/payment">缴费管理</router-link></a-menu-item>
        </a-menu>
      </a-layout-sider>
      <a-layout><a-layout-content style="padding:24px"><router-view /></a-layout-content></a-layout>
    </a-layout>
  </a-config-provider>
</template>
<script setup lang="ts"></script>
