# 5、解决 Maven 依赖问题（Spring AI 找不到）

> **日期：** 2026-07-14
> **问题现象：** `spring-ai-openai-spring-boot-starter:jar:unknown was not found`
> **根因：** Spring AI 版本升级后依赖重构，导致 artifactId 命名变更

---

## 一、问题分析

### 1.1 报错信息

```
org.springframework.ai:spring-ai-openai-spring-boot-starter:jar:unknown 
was not found in https://maven.aliyun.com/repository/public
```

### 1.2 根因排查过程

通过查询 Maven Central 仓库，发现：

| 检查项 | 结果 |
|--------|:----:|
| Spring AI BOM **1.1.8** 是否存在？ | ✅ 存在（Maven Central） |
| `spring-ai-openai-spring-boot-starter` 这个 artifact 是否存在？ | ❌ 仅存在于 **1.0.0-M6 及之前** |
| `spring-ai-openai` 这个 artifact 是否存在 **1.1.8** 版本？ | ✅ 存在（Maven Central） |

### 1.3 结论

**Spring AI 在 1.1.x 版本线进行了模块重构：**

| Spring AI 版本 | OpenAI 模块 artifactId |
|:-------------:|:----------------------:|
| **1.0.x** | `spring-ai-openai-***spring-boot-starter***` |
| **1.1.x / 2.0.x** | `spring-ai-openai`（去掉了 starter 后缀） |

我们在 pom.xml 中使用了旧名称 `spring-ai-openai-spring-boot-starter`，该名称在 1.1.8 版本中已不存在，所以 Maven 找不到对应的 jar 包。同时，由于之前拉取失败被 Maven 本地缓存了失败结果，导致后续尝试也直接跳过（不重新请求远程仓库）。

---

## 二、解决方案

### 方案 A（✅ 已执行）：修正 artifactId

#### 修改 pom.xml

**改动前：**
```xml
<dependency>
    <groupId>org.springframework.ai</groupId>
    <artifactId>spring-ai-openai-spring-boot-starter</artifactId>  <!-- ❌ 旧名称 -->
</dependency>
```

**改动后：**
```xml
<dependency>
    <groupId>org.springframework.ai</groupId>
    <artifactId>spring-ai-openai</artifactId>  <!-- ✅ 新名称 -->
</dependency>
```

#### 移除多余的 Milestones 仓库

Spring AI 1.1.8 **已在 Maven Central 全量发布**，阿里云镜像可直接获取，无需额外配置 Spring 仓库。

**已移除：**
```xml
<!-- 不再需要 -->
<repositories>
    <repository>
        <id>spring-milestones</id>
        <url>https://repo.spring.io/milestone</url>
    </repository>
</repositories>
```

### 方案 B（必须执行）：清除 Maven 本地缓存并强制刷新

由于之前失败的依赖被 Maven 缓存，需要强制刷新。请在 IDEA 终端或系统终端执行：

```bash
# 方式一：IDEA 中执行
# 打开 IDEA Terminal（Alt+F12），然后运行：

cd D:\project\diabetes-care\backend
./mvnw -U clean compile
```

```bash
# 方式二：在 IDEA Maven 面板操作
# 点击 Maven 侧边栏 → 点击「刷新」按钮（循环箭头图标）
# 或者勾选 「Always update snapshots」后刷新
```

| 参数 | 含义 |
|:----:|------|
| `-U` | **强制**更新快照/依赖，忽略本地缓存 |
| `clean` | 清除之前的编译产物 |
| `compile` | 重新编译（验证依赖是否全部下载成功） |

### 方案 C（备用）：若 Aliyun 镜像仍无法拉取

如果你是国内网络环境，Aliyun 仓库已完整镜像 Maven Central，理论上可直接拉取。如果仍有问题，可临时在 `pom.xml` 中添加 Maven Central 仓库：

```xml
<repositories>
    <repository>
        <id>central</id>
        <url>https://repo1.maven.org/maven2</url>
    </repository>
</repositories>
```

---

## 三、依赖验证清单

全部依赖下载成功后，确认以下关键依赖已出现在 Maven 面板中：

| 依赖 | 版本 | 来源 |
|------|:----:|:----:|
| `spring-boot-starter-web` | 3.3.13 | Maven Central |
| `mybatis-spring-boot-starter` | 3.0.3 | Maven Central |
| `mysql-connector-j` | 8.x（BOM） | Maven Central |
| **`spring-ai-openai`** | **1.1.8** | **Maven Central** |
| `spring-boot-starter-quartz` | 3.3.13 | Maven Central |
| `lombok` | 1.18.x | Maven Central |

---

## 四、操作步骤总结

```
1.  pom.xml 已修复 ✅（artifactId 已更正，Milestones 仓库已移除）
                           ↓
2.  执行：./mvnw -U clean compile    ← 你需要在终端执行此命令
                           ↓
3.  控制台显示 BUILD SUCCESS
                           ↓
4.  在 IDEA Maven 面板确认所有依赖下载成功
```

---

## 五、后续预防

为了避免再次遇到类似问题，后续在 pom.xml 中添加新依赖时请遵循以下检查步骤：

1. 先去 **Maven Central**（https://search.maven.org）搜索确认 artifact 是否存在
2. 注意不同版本间的 **API 变更 / 模块重命名**
3. 添加 Spring 生态的依赖时，优先查询官方文档确认 artifactId
