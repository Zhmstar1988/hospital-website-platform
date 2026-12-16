<template>
  <div>
    <h2>Prescription</h2>
    <a-table :columns="[{title:'ID',dataIndex:'id'},{title:'名称',dataIndex:'name'}]" :data-source="[]" bordered :pagination="false" />
  </div>
</template>
<script setup lang="ts"></script>
