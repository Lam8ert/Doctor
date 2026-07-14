# 7、项目推送至 Git 远程仓库

> **日期：** 2026-07-14
> **操作人：** Goose（AI 助手）
> **远程仓库：** `https://gitee.com/tanleiaccp/diabetes-care.git`
> **分支：** `master`

---

## 一、操作步骤记录

### 1.1 初始化 Git 仓库

```bash
cd D:\project\diabetes-care
git init
```

### 1.2 创建 .gitignore

在项目根目录创建 `.gitignore`，排除以下内容：

| 排除项 | 说明 |
|--------|------|
| `backend/target/` | Maven 编译产物 |
| `backend/mvnw` / `mvnw.cmd` / `.mvn/` | Maven Wrapper |
| `frontend/node_modules/` | Node 依赖 |
| `frontend/dist/` | 前端构建产物 |
| `.idea/` / `*.iml` | IDE 配置 |
| `application-*.yml` | 环境配置/密钥文件 |
| `*.log` | 日志文件 |
| `.DS_Store` / `Thumbs.db` | OS 系统文件 |

### 1.3 暂存所有文件

```bash
git add .
```

暂存的文件数：**38 个文件**

> ⚠️ 注意：Git 自动根据 `backend/.gitignore` 和 `frontend/.gitignore` 排除了 `mvnw`、`mvnw.cmd`、`node_modules/` 等无需提交的文件。

### 1.4 提交代码

```bash
git commit -m "feat: 初始化糖尿病防治健康管理项目

- 后端：Spring Boot 3.3.13 + Spring AI + MyBatis + MySQL
- 前端：Vue 3 + Vite + Vant + Pinia + Vue Router
- 数据库：完整 12 张表的设计与 SQL 脚本
- 文档：6 篇项目开发记录文档"
```

### 1.5 添加远程仓库

```bash
git remote add origin https://gitee.com/tanleiaccp/diabetes-care.git
```

### 1.6 推送到远程

```bash
git push -u origin "master"
```

---

## 二、推送结果

```
remote: Powered by GITEE.COM [1.1.23]
branch 'master' set up to track 'origin/master'.
To https://gitee.com/tanleiaccp/diabetes-care.git
 * [new branch]      master -> master
```

✅ **推送成功！** `master` 分支已与远程仓库关联。

---

## 三、提交清单（38 个文件）

### 根目录
| 文件 | 说明 |
|------|------|
| `.gitignore` | Git 忽略规则 |

### backend/（后端）
| 文件 | 说明 |
|------|------|
| `.gitattributes` | Git 属性配置 |
| `.gitignore` | 后端 Git 忽略规则 |
| `pom.xml` | Maven 依赖配置 |
| `BackendApplication.java` | Spring Boot 启动类 |
| `application.yml` | 应用配置文件 |
| `BackendApplicationTests.java` | 测试类 |

### database/（数据库）
| 文件 | 说明 |
|------|------|
| `diabetes_care_schema.sql` | 12 张表的建表脚本 |

### document/（开发文档）
| 文件 | 说明 |
|------|------|
| `1、沟通需求.md` | 需求文档 |
| `2、数据库设计.md` | 数据库设计文档 |
| `3、Springboot版本制定策略.md` | 版本评估文档 |
| `4、后端项目初始化与版本降级.md` | 后端初始化记录 |
| `5、解决Maven依赖问题.md` | Maven 排障记录 |
| `6、创建Vue3前端项目.md` | 前端创建记录 |

### frontend/（前端）
| 文件 | 说明 |
|------|------|
| `.gitignore` | 前端 Git 忽略规则 |
| `README.md` | 项目说明 |
| `index.html` | 入口 HTML |
| `package.json` / `package-lock.json` | NPM 依赖配置 |
| `vite.config.js` | Vite 构建配置 |
| `public/` | 静态资源 |
| `src/App.vue` | 根组件 |
| `src/main.js` | 入口 JS |
| `src/style.css` | 全局样式 |
| `src/router/index.js` | 路由配置（10 条路由） |
| `src/store/index.js` | Pinia 状态管理 |
| `src/utils/request.js` | Axios HTTP 封装 |
| `src/pages/` | 10 个页面组件 |

---

## 四、后续 Git 操作建议

### 日常开发流程

```bash
# 拉取最新代码
git pull

# 创建功能分支
git checkout -b feature/xxx

# 提交代码
git add .
git commit -m "feat: xxx"
git push origin feature/xxx

# 合并到主分支
git checkout master
git merge feature/xxx
```

### 提交信息规范

| 前缀 | 含义 |
|:----:|------|
| `feat:` | 新功能 |
| `fix:` | Bug 修复 |
| `docs:` | 文档更新 |
| `refactor:` | 代码重构 |
| `style:` | 样式调整 |
| `chore:` | 构建/工具变更 |
