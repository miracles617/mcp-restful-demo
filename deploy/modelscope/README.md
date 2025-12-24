# 魔塔(ModelScope)部署指南

## 部署步骤

### 1. 准备工作
- 注册魔塔账号: https://modelscope.cn
- 安装魔塔CLI: `pip install modelscope`

### 2. 创建应用空间

登录魔塔控制台，创建新的应用空间(Spaces):
- 选择 "Docker" 类型
- 设置应用名称，如 `mcp-restful-demo`

### 3. 上传代码

```bash
# 克隆项目到本地
git clone <your-repo>
cd <project>

# 登录魔塔
modelscope login

# 推送到魔塔
modelscope upload --space <your-space-name> .
```

### 4. 配置Dockerfile

魔塔会自动识别根目录的Dockerfile，或在Space设置中指定:
- Dockerfile路径: `deploy/modelscope/Dockerfile`

### 5. 环境变量配置

在Space设置中添加环境变量:
```
SERVER_PORT=8080
SPRING_PROFILES_ACTIVE=prod
```

### 6. 获取公网地址

部署成功后，魔塔会分配公网地址:
```
https://<your-space>.modelscope.cn
```

## 验证部署

```bash
# 测试API
curl https://<your-space>.modelscope.cn/api/users

# 访问Swagger
https://<your-space>.modelscope.cn/swagger-ui.html
```

## 连接MCP服务器

部署成功后，更新MCP服务器的环境变量:
```bash
export REST_API_URL=https://<your-space>.modelscope.cn
```

## 注意事项

1. 魔塔免费版有资源限制，适合演示
2. 生产环境建议使用付费版或其他云服务
3. H2内存数据库重启后数据会丢失，生产环境请使用MySQL
