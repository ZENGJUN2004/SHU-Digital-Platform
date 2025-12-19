<template>
  <el-card class="heatmap-card" header="上海大学各二级单位文明指数热力分布 (2025)">
    <div id="civilization-heatmap" style="width: 100%; height: 500px;"></div>
    
    <div class="ai-insight">
      <el-tag type="info">AI 赋能点：根据申报材料自动计算文明指数并推荐优秀单位</el-tag> 
    </div>
  </el-card>
</template>

<script setup>
import { onMounted } from 'vue';
import * as echarts from 'echarts';

onMounted(() => {
  const chartDom = document.getElementById('civilization-heatmap');
  const myChart = echarts.init(chartDom);
  
  // 模拟上海大学各二级学院文明指数数据 
  const data = [
    { name: '钱伟长学院', value: 98, level: '文明标兵单位' },
    { name: '文学院', value: 92, level: '文明单位' },
    { name: '理学院', value: 85, level: '创建单位' },
    { name: '美术学院', value: 95, level: '文明标兵单位' },
    { name: '计算机学院', value: 88, level: '文明单位' },
    { name: '悉尼工商学院', value: 91, level: '文明单位' }
  ];

  const option = {
    tooltip: {
      trigger: 'item',
      formatter: '{b} <br/>文明指数: {c} <br/>认定等级: {d}'
    },
    visualMap: {
      min: 70,
      max: 100,
      text: ['高', '低'],
      realtime: false,
      calculable: true,
      inRange: {
        color: ['#FFEBEE', '#EF9A9A', '#E57373', '#B02A30'] // 渐变色符合“上大红”色系
      }
    },
    series: [
      {
        name: '文明指数',
        type: 'treemap', // 采用矩形树图模拟区域热力分布 
        visibleMin: 300,
        label: {
          show: true,
          formatter: '{b}\n{c}分'
        },
        itemStyle: {
          borderColor: '#fff'
        },
        data: data.map(item => ({
          name: item.name,
          value: item.value,
          d: item.level
        }))
      }
    ]
  };

  myChart.setOption(option);
  
  // 响应式适配
  window.addEventListener('resize', () => myChart.resize());
});
</script>

<style scoped>
.heatmap-card {
  margin: 20px;
  border-radius: 8px;
}
.ai-insight {
  margin-top: 15px;
  padding: 10px;
  background-color: #f8f9fa;
  border-left: 4px solid #B02A30;
  font-size: 13px;
}
</style>