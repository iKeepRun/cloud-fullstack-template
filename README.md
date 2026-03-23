# Cloud Fullstack Template

企业级前后端全栈项目模板

## 📦 技术栈

### 后端
- **框架**: Spring Boot 3.2.0 + Spring Cloud Alibaba 2023.0.1.0
- **ORM**: MyBatis-Plus 3.5.5
- **数据库**: MySQL 8.0
- **缓存**: Redis + Redisson
- **认证授权**: Sa-Token 1.37.0
- **对象存储**: MinIO 8.5.7
- **API 文档**: Knife4j 4.3.0
- **注册中心**: Nacos 2.2.3
- **限流熔断**: Alibaba Sentinel

### 前端
- **框架**: React + TypeScript
- **样式**: Tailwind CSS
- **工具**: Vite / Webpack

## 📁 项目结构

```
cloud-fullstack-template/
├── server/              # 后端服务
│   ├── common/         # 通用模块
│   ├── demo/           # 业务示例模块
│   ├── oss/            # 对象存储模块
│   ├── gateway/        # 网关模块
│   └── sql/            # 数据库脚本
└── web/                # 前端应用
    └── src/            # 源代码
```

## 🚀 快速开始

### 后端启动

```bash
cd server
# 启动基础设施
docker-compose up -d mysql redis minio
# 构建并运行
mvn clean package -DskipTests
cd demo
java -jar target/demo-1.0.0-SNAPSHOT.jar
```

### 前端启动

```bash
cd web
npm install
npm run dev
```

## 📝 默认账号

- **用户名**: admin
- **密码**: admin123

## 📄 许可证

Apache 2.0
