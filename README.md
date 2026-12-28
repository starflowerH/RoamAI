# 🗺️ RoamAI — 基于 LLM 的个性化文旅智能导览系统

[![Java](https://img.shields.io/badge/Java-17-ED8B00?logo=openjdk&logoColor=white)](https://openjdk.org/)
[![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.2.4-6DB33F?logo=springboot&logoColor=white)](https://spring.io/projects/spring-boot)
[![MyBatis](https://img.shields.io/badge/MyBatis-3.0.3-C71A36)](https://mybatis.org/)
[![MariaDB](https://img.shields.io/badge/MariaDB-10.x+-003545?logo=mariadb&logoColor=white)](https://mariadb.org/)
[![Redis](https://img.shields.io/badge/Redis-6.x+-DC382D?logo=redis&logoColor=white)](https://redis.io/)

> 大创项目：基于 LLM 与 LBS 的个性化文旅导览智能体应用研究与实现

一个融合大语言模型（MiMo 等多协议接入）与景点数据的智能文旅导览后端系统，为游客提供 AI 驱动的景点问答、文化讲解、路线推荐及个性化收藏体验。

---

## ✨ 核心功能

| 模块 | 功能 | 说明 |
|------|------|------|
| 🤖 AI 智能导览 | 多协议 Agent 对话 | 接入 MiMo / 元器 / 通用协议大模型，支持景点问答、文化讲解与路线推荐 |
| 🏔️ 景点与收藏 | 检索与收藏管理 | 支持按关键词/类别筛选景点，以及个人收藏列表的增删改查 |
| 👤 用户与认证 | 多方式登录与账号管理 | 支持密码、短信验证码、邮箱验证码登录（Redis 缓存 + SMTP 邮件），BCrypt 加密与账号注销 |
| ⚙️ 后台管理 | Agent 与用户状态管理 | 支持管理员维护多 Agent 配置、启停状态及用户状态管控 |

---

## 🛠️ 技术栈

- **后端框架**：Java 17、Spring Boot 3.2.4（Spring Web、Spring Data Redis、Spring Mail、Spring Security Crypto）
- **持久层**：MyBatis Spring Boot Starter 3.0.3 + XML Mapper + MariaDB Driver
- **辅助工具**：Lombok、Maven Wrapper（`./mvnw` / `mvnw.cmd`）

---

## 📁 项目结构

```text
RoamAI/
├── pom.xml                                  # Maven 依赖与构建配置（Spring Boot 3.2.4 + Java 17）
├── mvnw / mvnw.cmd                          # Maven Wrapper（无需全局安装 Maven）
└── src/main/
    ├── java/com/starflowerh/roamai/
    │   ├── RoamAiApplication.java             # Spring Boot 启动类
    │   ├── controller/
    │   │   ├── LoginController.java         # /auth 认证与验证码接口
    │   │   ├── UserController.java          # /user 资料、状态管理与注销接口
    │   │   ├── AttractionController.java          # /attraction 景点检索与个人收藏接口
    │   │   └── AgentController.java         # /agent 智能体调用与配置管理接口
    │   ├── service/                         # 业务接口与实现（Agent / Email / Attraction / Login / User）
    │   ├── mapper/                          # MyBatis Mapper 接口
    │   ├── pojo/                            # 数据实体类
    │   ├── dto/                             # 请求 DTO 与响应 VO
    │   ├── common/Result.java               # 统一返回结构 Result<T>
    │   └── config/WebConfig.java            # CORS 跨域配置
    └── resources/
        ├── application.yml                  # 数据源、Redis 与邮件配置
        ├── mapper/*.xml                     # MyBatis XML SQL 映射
        └── static/index.html                # 静态展示页
```

---

## 🚀 快速开始

### 环境要求

- JDK 17+
- MariaDB / MySQL 10.x+
- Redis 6.x+

### 1. 创建数据库并配置连接

```sql
CREATE DATABASE roam_ai_db CHARACTER SET utf8mb4;
```

数据源、Redis 与 SMTP 邮件凭据均通过环境变量注入（见 `src/main/resources/application.yml` 中的占位符），不要把真实密码写回配置文件：

```bash
export DB_URL='jdbc:mariadb://localhost:3306/roam_ai_db?useUnicode=true&characterEncoding=utf8&useSSL=false&serverTimezone=Asia/Shanghai'
export DB_USERNAME=<YOUR_DB_USER>
export DB_PASSWORD=<YOUR_DB_PASSWORD>
export REDIS_HOST=localhost
export REDIS_PASSWORD=<YOUR_REDIS_PASSWORD>
export MAIL_USERNAME=<YOUR_MAIL_USERNAME>
export MAIL_PASSWORD=<YOUR_MAIL_PASSWORD>
```

### 2. 构建与运行

使用项目内置的 Maven Wrapper（推荐）或本机 `mvn`：

```bash
# Linux / macOS
./mvnw clean package -DskipTests
java -jar target/roamai-0.0.1-SNAPSHOT.jar --server.port=8088

# Windows PowerShell
.\mvnw.cmd clean package -DskipTests
java -jar target/roamai-0.0.1-SNAPSHOT.jar --server.port=8088
```

### 3. 接口快速验证

```bash
# 查询景点列表
curl http://localhost:8088/attraction/list

# 调用 AI 导览对话
curl -X POST http://localhost:8088/agent/use \
  -H "Content-Type: application/json" \
  -d '{"userId":1,"agentConfigId":"1","message":"介绍一下南岳衡山"}'
```

---

## 📊 核心数据表

| 表名 | 说明 |
|------|------|
| `login` | 登录账号（手机号 / 邮箱 / 加密密码） |
| `user` | 用户资料（昵称 / 头像 / 签名 / 状态） |
| `attraction` | 景点信息（名称 / 类别等） |
| `user_attraction` | 用户与收藏景点的关联记录 |
| `t_agent_config` | AI Agent 配置（provider / apiKey / baseUrl / 启停状态） |

> 旧库迁移（表名改为 `attraction` / `user_attraction`，列名 `hero_id` 改为 `attraction_id`）：
>
> ```sql
> RENAME TABLE hero TO attraction;
> RENAME TABLE user_signature_hero TO user_attraction;
> ALTER TABLE user_attraction RENAME COLUMN hero_id TO attraction_id;
> ```

---

## 🔌 API 接口一览

### 认证 `/auth`

| 方法 | 路径 | 说明 |
|------|------|------|
| `POST` | `/auth/code?phone=` | 获取短信验证码（60 秒冷却，单号每小时上限 5 次） |
| `POST` | `/auth/email-code?email=` | 发送邮箱验证码（60 秒冷却，单邮箱每小时上限 5 次） |
| `POST` | `/auth/register` | 账号注册 |
| `POST` | `/auth/login/password` | 密码登录 |
| `POST` | `/auth/login/code` | 短信验证码登录 |
| `POST` | `/auth/login/email-code` | 邮箱验证码登录 |
| `POST` | `/auth/reset-password` | 重置密码 |

### 用户 `/user`

| 方法 | 路径 | 说明 |
|------|------|------|
| `GET` | `/user/{userId}` | 查询用户信息 |
| `PUT` | `/user/update` | 更新用户资料 |
| `POST` | `/user/cancel` | 注销账号 |
| `GET` | `/user/manage/list` | 管理员：用户列表 |
| `PUT` | `/user/manage/status` | 管理员：更新用户状态 |

### 景点与收藏 `/attraction`

> 旧路径 `/hero/**` 保留为兼容别名，与 `/attraction/**` 等价。

| 方法 | 路径 | 说明 |
|------|------|------|
| `GET` | `/attraction/list` | 景点列表（支持关键词与属性筛选） |
| `GET` | `/attraction/my/list?userId=` | 我的收藏列表 |
| `POST` | `/attraction/my/save` | 批量保存收藏 |
| `POST` | `/attraction/my/add` | 新增收藏 |
| `PUT` | `/attraction/my/update` | 更新收藏信息 |
| `POST` | `/attraction/my/remove` | 取消收藏 |

### AI 导览 `/agent`

| 方法 | 路径 | 说明 |
|------|------|------|
| `GET` | `/agent/list?userId=` | 可用 Agent 列表 |
| `POST` | `/agent/use` | 与 AI Agent 对话 |
| `GET` | `/agent/manage/list` | 管理员：全部 Agent 配置 |
| `POST` | `/agent/manage/add` | 管理员：新增 Agent |
| `PUT` | `/agent/manage/status` | 管理员：启用/禁用 Agent |

---

## 📄 License

MIT License

---
> 🏫 衡阳师范学院 · 软件工程 · 大创项目
