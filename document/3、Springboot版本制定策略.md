# 3、Spring Boot 版本制定策略

> **日期：** 2026-07-14
> **主题：** 针对 IDEA 生成的项目（Spring Boot 4.0.7）进行版本评估与降级决策

---

## 一、背景

项目通过 IDEA 创建 Spring Boot 项目时，默认选择的最低版本为 `4.0.7`。由于该版本较新，担心与 Spring AI、MyBatis、MySQL 驱动等依赖存在兼容性问题，因此需要评估是否降级到更稳定的版本。

当前 `pom.xml` 核心配置：

```xml
<parent>
    <groupId>org.springframework.boot</groupId>
    <artifactId>spring-boot-starter-parent</artifactId>
    <version>4.0.7</version>
</parent>

<properties>
    <java.version>17</java.version>
</properties>

<dependencies>
    <!-- 注意：以下两个依赖名称存在问题 -->
    <dependency>
        <groupId>org.springframework.boot</groupId>
        <artifactId>spring-boot-starter-webmvc</artifactId>
    </dependency>
    <dependency>
        <groupId>org.springframework.boot</groupId>
        <artifactId>spring-boot-starter-webmvc-test</artifactId>
        <scope>test</scope>
    </dependency>
</dependencies>
```

---

## 二、版本现状调查

### 2.1 Spring Boot 官方版本发布情况

| 版本线 | 状态 | 最新版 | 说明 |
|--------|:----:|--------|------|
| **4.1.x** | ✅ 已发布 | 4.1.0 | 最新特性版本 |
| **4.0.x** | ✅ 已发布 | 4.0.7 | **当前项目所用** |
| **3.5.x** | ✅ 稳定版 | 3.5.16 | 推荐候选 |
| **3.4.x** | ✅ 稳定版 | 3.4.13 | — |
| **3.3.x** | ✅ 稳定版 | 3.3.13 | **强推荐（最稳妥）** |
| 3.2.x | 维护期 | 3.2.12 | 旧版 |
| 2.7.x | EOL | 2.7.18 | 已停止维护 |

> ✅ **结论：** Spring Boot 4.0.7 确实存在，属于 4.x 最新主线，**不是不存在或无效版本**。但它是 2025-2026 年发布的全新大版本，生态仍在完善中。

### 2.2 Spring AI 版本兼容性

Spring AI 是我们要集成的核心依赖，其版本与 Spring Boot 的兼容关系如下：

| Spring AI 版本 | 兼容 Spring Boot 版本 | 状态 |
|:--------------:|:---------------------:|:----:|
| **2.0.0** | 3.5.x / 4.0.x | ✅ 最新版 |
| **1.1.x**（1.1.8） | 3.3.x / 3.4.x | ✅ 稳定版 |
| 1.0.x | 3.2.x / 3.3.x | 旧版 |

### 2.3 当前 pom.xml 存在的问题

| 问题 | 详情 | 影响 |
|------|------|------|
| ❌ 依赖名称错误 | `spring-boot-starter-webmvc` → 应为 `spring-boot-starter-web` | 项目可能无法正确拉取依赖 |
| ❌ 测试依赖名称错误 | `spring-boot-starter-webmvc-test` → 应为 `spring-boot-starter-test` | 测试功能不可用 |
| ⚠️ Java 版本兼容 | SB 4.x 对 Java 版本要求可能高于 17 | 需要核实最低 JDK 要求 |

---

## 三、方案对比与推荐

### 方案 A（✅ 推荐）：Spring Boot 3.3.13 + Spring AI 1.1.8

| 维度 | 评估 |
|------|------|
| **成熟度** | ⭐⭐⭐⭐⭐ 经过了长时间的社区验证，Bug 修复充分 |
| **Spring AI 兼容** | ✅ Spring AI 1.1.8 完美支持 |
| **Java 兼容** | ✅ 完全支持 Java 17 |
| **MyBatis 兼容** | ✅ MyBatis-Spring-Boot 3.0.x 完美支持 |
| **MySQL 驱动兼容** | ✅ mysql-connector-j 8.x 完美支持 |
| **社区资源** | ⭐⭐⭐⭐⭐ 文档丰富，StackOverflow 问题覆盖全面 |
| **长期支持** | 仍在维护周期内 |

**总评：最稳妥的选择，适合商业项目。**

### 方案 B：Spring Boot 3.5.16 + Spring AI 2.0.0

| 维度 | 评估 |
|------|------|
| **成熟度** | ⭐⭐⭐⭐ 较新但稳定，社区反馈良好 |
| **Spring AI 兼容** | ✅ Spring AI 2.0.0 支持 |
| **Java 兼容** | ✅ 支持 Java 17+/21+ |
| **总体** | 前沿但风险可控 |

**总评：如果想用最新稳定版，这也是可选项。**

### 方案 C（不推荐）：长期在当前 4.0.7 上开发

| 维度 | 评估 |
|:----:|------|
| | ❌ Spring AI 官方主推兼容版本是 3.5.x 和 3.3.x，SB 4.x+Spring AI 2.0.0 的组合尚未经过大规模验证 |
| | ❌ 部分中间件（如 MyBatis、ShardingSphere 等）在 4.x 上的适配可能不完善 |
| | ❌ 中文社区参考资料极少，遇到问题排查困难 |

---

## 四、最终决策

### 选定方案：**方案 A — Spring Boot 3.3.13 + Spring AI 1.1.8**

选择理由：

1. **Spring AI 1.1.8** 是经过充分测试的稳定版本，对 DeepSeek 集成支持良好
2. **MyBatis-Plus / MyBatis** 在 Spring Boot 3.3.x 上兼容性有充分保障
3. **mysql-connector-j** 最新 8.x / 9.x 驱动均完美支持
4. Java 17 保持不变，无需升级 JDK
5. 海量的社区文档和问题解决方案可查

### 需要修改的 pom.xml 内容

```xml
<!-- 1. 父版本号 -->
<parent>
    <groupId>org.springframework.boot</groupId>
    <artifactId>spring-boot-starter-parent</artifactId>
    <version>3.3.13</version>
    <relativePath/>
</parent>

<!-- 2. Java 版本保持不变 -->
<properties>
    <java.version>17</java.version>
</properties>

<!-- 3. 修正依赖（后续添加） -->
<dependencies>
    <dependency>
        <groupId>org.springframework.boot</groupId>
        <artifactId>spring-boot-starter-web</artifactId>    <!-- 修正 -->
    </dependency>

    <dependency>
        <groupId>org.springframework.boot</groupId>
        <artifactId>spring-boot-starter-test</artifactId>    <!-- 修正 -->
        <scope>test</scope>
    </dependency>
</dependencies>
```

---

## 五、版本兼容对照表

| 依赖 | 推荐版本 | 兼容说明 |
|------|:--------:|----------|
| Spring Boot | **3.3.13** | 稳定 LTS 级别版本 |
| Spring AI | **1.1.8** | 完美兼容 3.3.x |
| Java | **17** | ✓ 保持 |
| MySQL Connector | **8.0.x 或 8.4.x** | 官方推荐 |
| MyBatis-Spring-Boot | **3.0.x** | 适配 Spring Boot 3.x |
| MyBatis-Plus（可选） | **3.5.x** | 适配 Spring Boot 3.x |
| Lombok（可选） | **1.18.x** | 常用 |
| Spring Boot Starter Validation | — | 用于参数校验 |

---

## 六、待执行的操作

- [ ] 修改 `pom.xml` 中 Spring Boot 版本为 `3.3.13`
- [ ] 修正 `spring-boot-starter-webmvc` → `spring-boot-starter-web`
- [ ] 修正 `spring-boot-starter-webmvc-test` → `spring-boot-starter-test`
- [ ] 添加 Spring AI 依赖
- [ ] 添加 MySQL Connector 依赖
- [ ] 添加 MyBatis 依赖
- [ ] 添加后续开发所需的其他依赖
