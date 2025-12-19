<template>
  <el-container class="main-layout">
    <el-aside width="240px">
      <el-menu 
        :default-active="activeMenu" 
        router 
        background-color="#304156" 
        text-color="#fff"
        active-text-color="#409EFF"
        @select="handleMenuSelect">
        <el-menu-item index="/dashboard">
          <el-icon><DataLine /></el-icon>
          <span>首页 Dashboard</span>
        </el-menu-item>
        <el-menu-item index="/learning">
          <el-icon><Notebook /></el-icon>
          <span>理论学习中心</span>
        </el-menu-item>
        <el-menu-item index="/media">
          <el-icon><Picture /></el-icon>
          <span>融媒体中心</span>
        </el-menu-item>
        <el-menu-item index="/opinion">
          <el-icon><Warning /></el-icon>
          <span>舆情防控中心</span>
        </el-menu-item>
        <el-menu-item index="/activity">
          <el-icon><Calendar /></el-icon>
          <span>校园文化活动</span>
        </el-menu-item>
        <el-menu-item index="/civilization">
          <el-icon><Medal /></el-icon>
          <span>精神文明建设</span>
        </el-menu-item>
      </el-menu>
    </el-aside>

    <el-container>
      <el-header style="display: flex; justify-content: space-between; align-items: center;">
        <div style="display: flex; align-items: center;">
          <img src="https://www.shu.edu.cn/images/logo.png" alt="SHU" style="height:35px; margin-right:15px; filter: brightness(0) invert(1);">
          <span style="font-size: 18px; font-weight: bold;">上海大学全域宣传思想文化平台</span>
        </div>
        <div style="display: flex; align-items: center; gap: 20px;">
          <el-radio-group v-model="currentRole" size="small">
            <el-radio-button label="minister">部长 (指挥舱)</el-radio-button>
            <el-radio-button label="student">师生 (服务端)</el-radio-button>
          </el-radio-group>
          <el-avatar size="small" icon="UserFilled" style="background: #fff; color: #B02A30;"></el-avatar>
          <AIAssistant />
        </div>
      </el-header>
      
      <el-main>
        <router-view />
      </el-main>
    </el-container>
  </el-container>
</template>

<script setup>
import { ref } from 'vue';
import { useRoute } from 'vue-router';
import AIAssistant from './AIAssistant.vue';

const route = useRoute();
const currentRole = ref('minister');
const activeMenu = ref('/dashboard');

const handleMenuSelect = (index) => {
  activeMenu.value = index;
};
</script>

<style scoped>
.main-layout {
  height: 100vh;
}

#subapp-container {
  min-height: 600px;
  background: #fff;
  padding: 20px;
}

.loading-status {
  text-align: center;
  padding: 50px;
  color: #909399;
}
</style>