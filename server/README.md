# Cloud Template

企业级 Spring Cloud Alibaba 后端项目模板

## ⚡ 快速开始

查看 [QUICKSTART.md](./QUICKSTART.md) 实现 5分钟快速上手！

### 默认账号
- 用户名: `admin`
- 密码: `admin123`

## 🏗️ 架构

```
cloud-template/
├── sql/                    # 数据库建表语句
├── common/                 # 通用工具模块
├── oss/                    # 对象存储服务 (Minio)
├── gateway/                # API 网关
└── demo/                   # 业务示例模块
```

## 🛠️ 技术栈

| 组件 | 技术选型 |
|------|---------|
| 框架 | Spring Cloud Alibaba 2023.0.1.0 |
| 框架 | Spring Boot 3.2.0 |
| ORM | MyBatis-Plus 3.5.5 |
| 缓存 | Redis + Redisson |
| 认证授权 | Sa-Token 1.37.0 |
| 对象存储 | Minio 8.5.7 |
| API文档 | Knife4j 4.3.0 |
| 数据库 | MySQL 8.0 |
| 注册中心 | Nacos 2.2.3 |
| 限流熔断 | Alibaba Sentinel |

## 📦 模块依赖

```
common (无业务依赖)
  ↑
oss ───────────── (仅Minio依赖)
  ↑
demo ─────────── (MyBatis-Plus/Redis依赖)
  ↑
gateway ──────── (仅网关/认证/限流依赖，不依赖demo/oss)
```

## 🚀 启动方式

### 本地开发（最小化）

```bash
# 1. 启动基础设施
docker-compose up -d mysql redis minio

# 2. 初始化数据库
mysql -h 127.0.0.1 -u root -proot123456 < sql/db_init.sql

# 3. 构建项目
mvn clean package -DskipTests

# 4. 启动 Demo 模块
cd demo
java -jar target/demo-1.0.0-SNAPSHOT.jar
```

### Docker 完整部署

```bash
docker-compose up -d
```

## 📚 API 文档

| 服务 | 地址 |
|------|------|
| Demo API | http://localhost:8083 |
| OSS API | http://localhost:8082 |
| Gateway | http://localhost:8081 |
| Knife4j 文档 | http://localhost:8083/doc.html |
| Nacos | http://localhost:8848/nacos |
| Sentinel | http://localhost:8858 |

## ✨ 核心特性

### 安全特性
- BCrypt 密码加密
- Sa-Token 统一认证
- XSS 过滤
- SQL 注入防护
- 防重复提交
- 敏感数据脱敏
- CORS 跨域配置

### API 标准化
- RESTful API 设计
- 统一响应格式
- 全局异常处理
- 参数校验
- Knife4j 文档

### 性能优化
- Redis 缓存
- MyBatis-Plus 分页
- HikariCP 连接池
- Redisson 分布式锁

## 📊 数据库表

| 表名 | 说明 |
|------|------|
| sys_user | 系统用户表 |
| sys_role | 系统角色表 |
| sys_menu | 系统菜单表 |
| sys_user_role | 用户角色关联表 |
| sys_file | 文件管理表 |
| demo_product | 示例商品表 |
| demo_order | 示例订单表 |
| demo_order_item | 示例订单项表 |

## 🔧 环境变量

| 变量 | 说明 | 默认值 |
|------|------|---------|
| MYSQL_HOST | MySQL地址 | localhost |
| MYSQL_PASSWORD | MySQL密码 | root123456 |
| REDIS_HOST | Redis地址 | localhost |
| MINIO_ENDPOINT | Minio地址 | http://localhost:9000 |
| NACOS_SERVER | Nacos地址 | localhost:8848 |

## 📂 项目结构

```
src/main/java/com/example/
├── common/                    # 通用模块
│   ├── annotation/            # 自定义注解
│   ├── aspect/                # AOP切面
│   ├── config/                # 配置类
│   ├── entity/                # 基础实体
│   ├── request/               # 请求DTO
│   ├── response/              # 响应DTO
│   ├── xss/                   # XSS过滤器
│   ├── GlobalResult.java      # 统一响应
│   ├── GlobalExceptionHandler.java
│   ├── BusinessException.java
│   ├── Constants.java
│   └── Utils.java
├── oss/                       # OSS模块
│   ├── controller/
│   ├── service/
│   ├── mapper/
│   └── entity/
└── demo/                      # Demo模块
    ├── controller/
    ├── service/
    ├── mapper/
    ├── entity/
    └── request/
```

## 📄 许可证

Apache 2.0
