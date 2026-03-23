# 快速启动指南

## 🚀 5分钟快速上手

### 1. 基础设施启动（Docker）

```bash
# 启动 MySQL、Redis、Minio
docker-compose up -d mysql redis minio
```

### 2. 数据库初始化

使用 MySQL 客户端连接，执行 `sql/db_init.sql` 文件：

```bash
mysql -h 127.0.0.1 -u root -proot123456 < sql/db_init.sql
```

### 3. 构建项目

```bash
mvn clean package -DskipTests
```

### 4. 启动服务

```bash
# 启动 Demo 模块（包含完整业务示例）
cd demo
java -jar target/demo-1.0.0-SNAPSHOT.jar
```

### 5. 访问应用

- **API文档**: http://localhost:8083/doc.html
- **默认账号**: admin / admin123

## 📝 测试流程

### 登录获取Token

```bash
curl -X POST http://localhost:8083/auth/login \
  -H "Content-Type: application/json" \
  -d '{"username":"admin","password":"admin123"}'
```

### 使用Token访问API

```bash
# 替换 YOUR_TOKEN 为登录返回的 token
curl -X GET http://localhost:8083/product/list \
  -H "Authorization: YOUR_TOKEN"
```

## 💡 开箱即用数据

已预置以下测试数据：

| 类型 | 说明 |
|------|------|
| 用户 | admin / admin123 |
| 商品 | 8个示例商品 |
