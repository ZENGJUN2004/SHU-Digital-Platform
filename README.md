# 上海大学全域宣传思想文化平台

## 项目介绍

上海大学全域宣传思想文化平台是一个基于AI赋能的宣传思想文化管理平台，集成了理论学习、舆情防控、融媒体中心、校园文化活动和精神文明建设等核心功能模块。

## 技术栈

- **前端框架**：Vue 3 + Element Plus
- **构建工具**：Vite
- **路由管理**：Vue Router
- **数据可视化**：ECharts
- **AI 服务**：Ollama API（本地部署gemma3:1b模型）
- **开发语言**：JavaScript

## 功能模块

### 1. 首页 Dashboard
- 实时舆情热力图
- 内容生产趋势图
- AI 待办提醒
- 数据统计卡片

### 2. 理论学习中心
- 学习计划管理
- AI 内容审核
- 台账报送
- 政治风控审核
- 师生学习舱

### 3. 舆情防控中心
- 舆情监测
- AI 风险评估
- 处置流程
- 结果反馈

### 4. 融媒体中心
- AI 内容创作
- 内容优化
- 多平台发布
- 内容审核

### 5. 校园文化活动
- 活动审批
- 活动管理
- AI 宣传文案生成

### 6. 精神文明建设
- 文明指数监测
- AI 标兵评选推荐
- 文明创建活动管理

## 安装与运行

### 环境要求

- Node.js >= 16.0.0
- npm >= 8.0.0
- Ollama 服务（本地部署，用于AI功能）

### 安装步骤

1. 克隆项目到本地
```bash
git clone <repository-url>
cd shu-digital-platform
```

2. 安装依赖
```bash
npm install
```

3. 启动开发服务器
```bash
npm run dev
```

4. 访问平台
```
http://localhost:3000
```

### 构建生产版本

```bash
npm run build
```

构建产物将生成在 `dist` 目录下。

## AI 配置

### 本地 LLM 部署

1. 安装 Ollama
   - 下载地址：https://ollama.com/
   - 安装后启动 Ollama 服务

2. 拉取模型
```bash
ollama pull gemma3:1b
```

3. 配置 AI 服务
   - 项目默认使用 `http://localhost:11434/api` 作为 Ollama API 地址
   - 模型名称：`gemma3:1b`
   - 如需修改配置，请编辑 `src/services/aiService.js` 文件

## 项目结构

```
shu-digital-platform/
├── src/
│   ├── components/         # 组件
│   ├── views/             # 页面
│   ├── services/          # 服务
│   ├── router/            # 路由配置
│   ├── App.vue            # 根组件
│   └── main.js           # 入口文件
├── index.html             # HTML 模板
├── package.json           # 依赖配置
├── vite.config.js         # Vite 配置
└── README.md              # 项目说明
```

## 权限管理

当前版本实现了前端角色切换功能，支持两种角色：
- **部长 (指挥舱)**：管理权限，可访问所有模块
- **师生 (服务端)**：普通用户权限，部分功能受限

## 开发说明

### 路由配置

路由配置文件位于 `src/router/index.js`，可根据需求添加或修改路由。

### 组件开发

1. 在 `src/views/` 目录下创建新的页面组件
2. 在路由配置中添加对应的路由规则
3. 在 `src/components/` 目录下创建可复用组件

### AI 服务调用

使用 `aiService.js` 提供的 API 调用 AI 功能：

```javascript
import aiService from './services/aiService';

// 生成内容
const content = await aiService.generateContent(prompt);

// 审核内容
const auditResult = await aiService.auditContent(content);

// 分析数据
const analysis = await aiService.analyzeData(data);
```

## 注意事项

1. **AI 服务依赖**：项目依赖本地部署的 Ollama 服务，使用前请确保 Ollama 服务已启动
2. **端口占用**：默认使用 3000 端口，如需修改请编辑 `vite.config.js`
3. **浏览器兼容性**：建议使用 Chrome、Firefox 或 Edge 最新版本
4. **数据安全**：当前版本无用户认证，请勿用于生产环境

## 未来规划

1. 实现完整的用户认证和权限管理系统
2. 支持多模态模型集成
3. 增强数据可视化功能
4. 实现云服务器部署方案
5. 扩展更多 AI 赋能场景

## 贡献

欢迎提交 Issue 和 Pull Request，共同完善项目。

## 许可证

MIT License
