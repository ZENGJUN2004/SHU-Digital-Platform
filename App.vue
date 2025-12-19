<template>
  <div id="app">
    <MainLayout />
  </div>
</template>

<script setup>
import MainLayout from './MainLayout.vue';
</script>

<style>
:root {
  --shu-red: #B02A30;
  --shu-blue: #003D7C;
  --sidebar-bg: #304156;
}

body {
  margin: 0;
  font-family: "Helvetica Neue", Helvetica, "PingFang SC", Arial, sans-serif;
  background: #f5f7fa;
}

#app {
  height: 100vh;
  width: 100vw;
  overflow: hidden;
}
</style>