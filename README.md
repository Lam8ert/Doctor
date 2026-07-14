# 糖尿病防治健康管理 App

> 基于 **Spring Boot 3.3.13 + Vue 3 + DeepSeek AI** 的糖尿病健康管理移动端 H5 应用

## 🚀 快速启动

### 前置要求

| 工具 | 版本要求 | 获取方式 |
|:----:|:--------:|:---------|
| **JDK** | 17+ | [Adoptium](https://adoptium.net/) |
| **Node.js** | 18+ | [nodejs.org](https://nodejs.org/) |
| **MySQL** | 8.0+ | [mysql.com](https://dev.mysql.com/downloads/) |
| **Maven** | 3.6+ | 后端使用 `mvnw` 自动下载 |

### 第一步：初始化数据库

双击 `init-database.bat`，输入 MySQL root 密码即可自动创建数据库和所有表。

或手动执行：
```bash
mysql -u root -p < database/diabetes_care_schema.sql
```

### 第二步：修改数据库连接配置

编辑 `backend/src/main/resources/application.yml`，修改：
```yaml
spring:
  datasource:
    username: root          # 改为你的 MySQL 用户名
    password: your_password  # 改为你的 MySQL 密码
```

### 第三步：配置 DeepSeek API Key

确保 `application.yml` 中已配置有效的 DeepSeek API Key：
```yaml
spring:
  ai:
    openai:
      api-key: sk-your-api-key-here
      base-url: https://api.deepseek.com
```

### 第四步：启动后端

**方式一：双击脚本**
```
双击 start-backend.bat
```

**方式二：命令行**
```bash
cd backend
mvnw spring-boot:run
```

首次启动会下载 Maven 和所有依赖，耗时约 3-5 分钟。

后端启动后访问：`http://localhost:8080`

### 第五步：启动前端

**方式一：双击脚本**
```
双击 start-frontend.bat
```

**方式二：命令行**
```bash
cd frontend
npm install
npm run dev
```

前端启动后访问：`http://localhost:3000`

---

## 📱 功能预览

| 页面 | 功能 | 是否需要登录 |
|:----:|:----:|:------------:|
| 🏠 首页 | 轮播图 + AI 医师入口 + 科普文章 | ❌ |
| 💬 医师对话 | 与赵晓峰/孙亚琴/周伟三位 AI 医师对话 | ✅ |
| 🤖 AI 助手 | 通用健康 AI 助手 | ✅ |
| 📋 生活方案 | AI 定制个性化饮食/运动/作息方案 | ✅ |
| ✅ 健康打卡 | 每日饮食/运动/作息打卡 | ✅ |
| 📰 健康资讯 | AI 定时抓取的最新健康科普 | ❌ |
| ⚠️ 风险评估 | AI 糖尿病风险评估 | ✅ |
| 👤 个人中心 | 个人信息管理 + 身体指标 | ✅ |

---

## 🏗️ 项目结构

```
diabetes-care/
├── backend/                  # Spring Boot 后端
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/com/eduplus/diabetes/care/
│   │   │   │   ├── config/         # 配置类
│   │   │   │   ├── common/         # 统一响应/异常/工具
│   │   │   │   ├── entity/         # 12 个实体类
│   │   │   │   ├── mapper/         # MyBatis 接口
│   │   │   │   ├── service/        # 业务逻辑
│   │   │   │   │   ├── impl/       # 业务实现
│   │   │   │   │   └── ai/         # AI 服务（DeepSeek）
│   │   │   │   ├── controller/     # 14 个 API 控制器
│   │   │   │   ├── dto/            # 请求/响应 DTO
│   │   │   │   └── task/           # Quartz 定时任务
│   │   │   └── resources/
│   │   │       ├── mapper/         # MyBatis XML 映射
│   │   │       └── application.yml # 应用配置
│   │   └── test/
│   └── pom.xml
├── frontend/                 # Vue 3 前端
│   └── src/
│       ├── pages/            # 10 个页面组件
│       ├── router/           # 路由配置
│       ├── store/            # Pinia 状态管理
│       ├── utils/            # 工具函数
│       │   ├── request.js    # Axios 封装
│       │   └── api.js        # 统一 API 层
│       ├── App.vue           # 根组件
│       └── main.js           # 入口
├── database/                 # SQL 脚本
│   └── diabetes_care_schema.sql
├── document/                 # 开发文档（9 篇）
├── start-backend.bat         # 后端启动脚本
├── start-frontend.bat        # 前端启动脚本
└── init-database.bat         # 数据库初始化脚本
```

---

## 📡 API 接口一览

| 方法 | 路径 | 说明 |
|:----:|:----|:-----|
| POST | `/api/auth/login` | 用户登录 |
| POST | `/api/user/register` | 用户注册 |
| GET  | `/api/user/info` | 获取用户信息 |
| PUT  | `/api/user/info` | 更新用户信息 |
| GET  | `/api/banners` | 轮播图列表 |
| GET  | `/api/doctors` | AI 医师列表 |
| GET  | `/api/doctors/{id}` | 医师详情 |
| POST | `/api/chat/sessions` | 创建会话 |
| GET  | `/api/chat/sessions` | 会话列表 |
| GET  | `/api/chat/sessions/{id}/messages` | 历史消息 |
| POST | `/api/chat/sessions/{id}/messages` | 发送消息 |
| GET  | `/api/articles` | 资讯列表 |
| GET  | `/api/articles/{id}` | 资讯详情 |
| POST/DELETE | `/api/articles/{id}/favorite` | 收藏/取消 |
| GET  | `/api/articles/{id}/favorite/status` | 收藏状态 |
| GET  | `/api/favorites` | 收藏列表 |
| POST | `/api/check-in` | 提交打卡 |
| GET  | `/api/check-in/today` | 今日打卡 |
| GET  | `/api/check-in/history` | 打卡历史 |
| POST | `/api/risk/assess` | 风险评估 |
| GET  | `/api/risk/history` | 评估历史 |
| POST | `/api/plans/generate` | 生成方案 |
| GET  | `/api/plans/active` | 当前方案 |
| PUT  | `/api/lifestyles` | 保存生活习惯 |
| GET  | `/api/lifestyles` | 获取生活习惯 |
| GET  | `/api/health-trends` | 健康趋势 |

---

## 🔑 技术亮点

- **AI 集成**：通过 Spring AI + DeepSeek 实现智能对话、方案生成、风险评估、资讯抓取
- **三位 AI 医师**：赵晓峰（专业严谨）、孙亚琴（温和亲切）、周伟（权威自信）
- **JWT 鉴权**：灵活设计，支持匿名访问 + 登录用户扩展功能
- **两次信息录入**：注册时录入身体指标，定制方案时补充生活习惯
- **定时资讯抓取**：Quartz 每天 08:00/20:00 自动抓取健康资讯
- **健康趋势分析**：基于打卡和评估数据展示个人健康变化趋势
