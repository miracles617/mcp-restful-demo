# 基于MCP的RESTful服务封装技术及其在智能体中的应用

## 项目简介

本项目实现了将传统RESTful服务通过MCP（Model Context Protocol）协议封装，使其能够被AI智能体和大语言模型直接调用的技术方案。

## 技术栈

- **后端服务**: Spring Boot 3.x + Java 17
- **MCP服务器**: Node.js + ES Module
- **数据库**: H2 (内存数据库)
- **API文档**: OpenAPI 3.0 / Swagger

## 项目结构

```
├── restful-service/          # Spring Boot RESTful服务
│   ├── src/main/java/com/example/mcp/
│   │   ├── controller/       # REST控制器
│   │   ├── service/          # 业务逻辑层
│   │   ├── repository/       # 数据访问层
│   │   ├── entity/           # 实体类
│   │   ├── dto/              # 数据传输对象
│   │   └── config/           # 配置类
│   └── pom.xml
├── mcp-server/               # MCP协议封装服务
│   ├── src/
│   │   ├── index.js          # MCP服务器主入口
│   │   ├── http-server.js    # HTTP测试服务器
│   │   ├── rest-client.js    # RESTful客户端
│   │   └── test-client.js    # 测试脚本
│   └── package.json
├── deploy/                   # 部署配置
│   ├── modelscope/           # 魔塔部署
│   └── coze/                 # Coze集成指南
└── docs/                     # 项目文档
```

## 快速开始

### 1. 启动RESTful服务

```bash
cd restful-service
mvn spring-boot:run
```

服务地址: http://localhost:8080
Swagger UI: http://localhost:8080/swagger-ui.html

### 2. 启动MCP HTTP测试服务器

```bash
cd mcp-server
npm install
npm run http
```

访问 http://localhost:3001 测试MCP工具

### 3. 测试连通性

```bash
cd mcp-server
npm test
```

## MCP工具列表

| 工具名 | 描述 |
|--------|------|
| get_all_users | 获取所有用户列表 |
| get_user_by_id | 根据ID获取用户信息 |
| get_users_by_department | 获取指定部门的用户 |
| create_user | 创建新用户 |
| get_all_orders | 获取所有订单 |
| get_order_by_id | 根据ID获取订单详情 |
| get_orders_by_status | 根据状态获取订单 |
| get_order_statistics | 获取订单统计信息 |
| get_all_inventory | 获取所有库存记录 |
| get_inventory_by_warehouse | 获取仓库库存 |
| get_low_stock_alerts | 获取库存预警 |

## 部署指南

### 魔塔部署

详见 [deploy/modelscope/README.md](deploy/modelscope/README.md)

### Coze智能体集成

详见 [deploy/coze/README.md](deploy/coze/README.md)

## Kiro MCP配置

项目已包含 `.kiro/settings/mcp.json` 配置文件，可直接在Kiro中使用MCP工具。

## 相关文档

- [API接口文档](docs/api-reference.md)
- [架构设计文档](docs/architecture.md)
