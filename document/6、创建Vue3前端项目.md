# 6、创建 Vue 3 前端项目

> **日期：** 2026-07-14
> **操作人：** Goose（AI 助手）
> **涉及目录：** `frontend/`

---

## 一、操作概要

在 `frontend/` 目录下创建基于 **Vue 3 + Vite** 的前端项目，安装核心依赖，搭建页面结构和基础配置。

---

## 二、执行命令记录

### 2.1 创建 Vue 3 项目脚手架

```bash
cd D:\project\diabetes-care\frontend
npm create vite@latest . -- --template vue
```

该命令在当前目录下生成 Vue 3 项目骨架（`public/`、`src/`、`vite.config.js`、`index.html` 等）。

### 2.2 安装基础依赖

```bash
npm install
```

### 2.3 安装核心运行时依赖

```bash
npm install vue-router@4 pinia axios vant dayjs echarts vue-echarts
```

| 依赖 | 版本 | 用途 |
|------|:----:|------|
| `vue-router` | 4.x | 前端路由（页面导航） |
| `pinia` | 3.x | 状态管理（替代 Vuex） |
| `axios` | 1.x | HTTP 请求（调用后端 API） |
| `vant` | 4.x | 移动端 UI 组件库（H5 手机风格） |
| `dayjs` | 1.x | 日期时间处理 |
| `echarts` + `vue-echarts` | 6.x + 8.x | 图表展示（健康趋势） |

### 2.4 安装开发依赖

```bash
npm install -D @vant/auto-import-resolver unplugin-vue-components unplugin-auto-import
```

| 依赖 | 用途 |
|------|------|
| `@vant/auto-import-resolver` | Vant 组件自动导入解析器 |
| `unplugin-vue-components` | 自动按需导入 Vant 组件 |
| `unplugin-auto-import` | 自动导入 Vue API（ref、reactive 等） |

---

## 三、项目结构与文件说明

```
frontend/
├── index.html                    # 入口 HTML
├── package.json                  # 依赖配置（见上方清单）
├── vite.config.js                # Vite 配置（含代理、Vant 自动导入、别名）
├── public/
│   └── favicon.svg               # 网站图标
└── src/
    ├── main.js                   # 应用入口（注册 Pinia、Router、Vant）
    ├── App.vue                   # 根组件（底部 TabBar 导航栏）
    ├── style.css                 # 全局样式
    ├── router/
    │   └── index.js              # 路由配置（10 个页面路由）
    ├── store/
    │   └── index.js              # Pinia 状态管理（用户登录态）
    ├── utils/
    │   └── request.js            # Axios 封装（拦截器、Token 管理）
    ├── pages/
    │   ├── Home.vue              # 首页（轮播图 + 医师 + 科普）
    │   ├── Lifestyle.vue         # 生活方案（定制/展示/打卡入口）
    │   ├── HealthInfo.vue        # 健康咨询（资讯列表 + 收藏入口）
    │   ├── AIAssistant.vue       # AI 助手（对话界面）
    │   ├── Profile.vue           # 个人中心（菜单列表）
    │   ├── DoctorChat.vue        # 医师对话（与 AI 医生聊天）
    │   ├── ArticleDetail.vue     # 文章详情（含收藏按钮）
    │   ├── CheckIn.vue           # 健康打卡（饮食/运动/作息）
    │   ├── Favorites.vue         # 收藏夹（已收藏文章列表）
    │   └── RiskAssessment.vue    # 风险评估（信息录入 + 结果显示）
    └── components/               # 公共组件目录（待后续填充）
```

---

## 四、路由表

| 路径 | 页面 | 说明 |
|------|------|------|
| `/` | Home | App 首页 |
| `/lifestyle` | Lifestyle | 生活方案页 |
| `/health-info` | HealthInfo | 健康咨询页 |
| `/ai-assistant` | AIAssistant | AI 助手页 |
| `/profile` | Profile | 个人中心页 |
| `/doctor/:id` | DoctorChat | 医师对话 |
| `/article/:id` | ArticleDetail | 文章详情 |
| `/check-in` | CheckIn | 健康打卡 |
| `/favorites` | Favorites | 收藏夹 |
| `/risk-assessment` | RiskAssessment | 风险评估 |

底部 TabBar 仅在首页、生活方案、健康咨询、AI 助手、个人中心这 5 个主页面显示。

---

## 五、核心配置说明

### 5.1 Vite 配置（`vite.config.js`）

```javascript
// 关键配置：
server:
  port: 3000                // 开发服务器端口
  proxy: /api → localhost:8080  // 请求代理到后端 Spring Boot

resolve:
  alias: @ → src/           // 路径别名
```

### 5.2 Axios 封装（`src/utils/request.js`）

- baseURL: `/api`（自动匹配 Vite 代理）
- 自动携带 Token（从 localStorage 读取）
- 401 响应自动清除 Token

### 5.3 底部导航（`App.vue`）

使用 Vant 的 `Tabbar` 组件实现 5 个主页面切换，次级页面（医师对话、文章详情等）自动隐藏 TabBar。

---

## 六、启动方式

```bash
cd D:\project\diabetes-care\frontend
npm run dev
```

启动后访问 `http://localhost:3000` 即可预览效果。

---

## 七、与后端接口约定

所有 API 请求均以 `/api` 为前缀，Vite 开发服务器会自动代理到 `http://localhost:8080`。

| 方法 | 路径 | 说明 |
|------|------|------|
| POST | `/api/auth/login` | 用户登录 |
| GET | `/api/user/info` | 获取用户信息 |
| GET | `/api/articles` | 获取健康资讯列表 |
| GET | `/api/doctors` | 获取 AI 医师列表 |
| POST | `/api/risk/assess` | 提交风险评估 |
| GET | `/api/plans` | 获取生活方案 |
| ... | ... | ... |

> 后端接口待后续统一实现。
