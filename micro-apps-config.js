// src/config/micro-apps.js
const microApps = [
  {
    name: 'shu-learning-center', // 模块一：理论学习中心
    entry: '//localhost:8001',   // 子应用开发环境地址
    container: '#subapp-container',
    activeRule: '/learning',
    props: { platformName: '数智上大', role: 'minister' } // 传给子应用的初始数据
  },
  {
    name: 'shu-media-center',    // 模块二：融媒体中心
    entry: '//localhost:8002',
    container: '#subapp-container',
    activeRule: '/media',
  },
  {
    name: 'shu-opinion-center',  // 模块三：舆情防控中心
    entry: '//localhost:8003',
    container: '#subapp-container',
    activeRule: '/opinion',
  },
  // ... 其他中心依次注册
];

export default microApps;