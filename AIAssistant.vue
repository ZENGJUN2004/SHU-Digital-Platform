<template>
  <div class="ai-float-ball">
    <el-popover placement="top" :width="400" trigger="click">
      <template #reference>
        <el-button type="primary" circle icon="ChatLineRound" style="border-radius: 50%; width: 40px; height: 40px; display: flex; align-items: center; justify-content: center;">
          <el-icon><ChatLineRound /></el-icon>
        </el-button>
      </template>
      <div class="ai-chat">
        <el-input 
          v-model="query" 
          placeholder="输入指令，如：生成本周校报初稿、审核舆情内容" 
          @keyup.enter="callAI"
        />
        <el-button 
          type="primary" 
          @click="callAI" 
          :loading="loading"
          style="margin-top: 10px; width: 100%;"
        >
          {{ loading ? 'AI 思考中...' : '执行' }}
        </el-button>
        
        <div v-if="aiResponse" class="ai-response" style="margin-top: 15px; padding: 10px; background: #f0f9eb; border-radius: 4px; font-size: 14px;">
          <h4 style="margin: 0 0 10px 0; color: #67C23A;">AI 回复：</h4>
          <div v-html="aiResponse"></div>
        </div>
      </div>
    </el-popover>
  </div>
</template>

<script setup>
import { ref } from 'vue';
import aiService from './services/aiService';

const query = ref('');
const aiResponse = ref('');
const loading = ref(false);

const callAI = async () => {
  if (!query.value.trim()) {
    return;
  }
  
  loading.value = true;
  try {
    const response = await aiService.generateContent(query.value);
    aiResponse.value = response.replace(/\n/g, '<br>');
  } catch (error) {
    aiResponse.value = `AI 服务调用失败：${error.message}`;
  } finally {
    loading.value = false;
  }
};
</script>

<style scoped>
.ai-float-ball {
  position: fixed;
  bottom: 40px;
  right: 40px;
  z-index: 999;
}

.ai-chat {
  display: flex;
  flex-direction: column;
}

.ai-response {
  max-height: 200px;
  overflow-y: auto;
}
</style>