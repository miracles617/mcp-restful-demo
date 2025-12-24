# Coze平台集成指南

## 概述

Coze是字节跳动推出的AI智能体开发平台，支持通过插件方式集成外部API。

## 集成方式

### 方式一: API插件 (推荐)

1. 登录Coze平台: https://www.coze.cn

2. 创建新Bot，进入"插件"设置

3. 选择"创建插件" → "API插件"

4. 配置API信息:
   - 名称: `企业管理服务`
   - 基础URL: `https://<your-modelscope-space>.modelscope.cn`

5. 添加API端点:

```yaml
# 用户管理
- 名称: 获取所有用户
  方法: GET
  路径: /api/users
  
- 名称: 获取用户详情
  方法: GET
  路径: /api/users/{id}
  参数: id (路径参数, 必填)

# 订单管理  
- 名称: 获取所有订单
  方法: GET
  路径: /api/orders

- 名称: 获取订单统计
  方法: GET
  路径: /api/orders/statistics

# 库存管理
- 名称: 获取库存预警
  方法: GET
  路径: /api/inventory/alerts
```

6. 保存并发布插件

### 方式二: OpenAPI导入

1. 获取OpenAPI文档:
```
https://<your-space>.modelscope.cn/api-docs
```

2. 在Coze插件设置中选择"导入OpenAPI"

3. 粘贴OpenAPI JSON内容

4. Coze会自动解析并创建所有API端点

## 创建智能体

### Bot配置示例

```
名称: 企业管理助手
描述: 帮助查询用户、订单和库存信息的智能助手

人设提示词:
你是一个企业管理助手，可以帮助用户:
1. 查询员工信息和部门人员
2. 查看订单状态和统计数据
3. 监控库存预警

当用户询问相关问题时，调用对应的API获取数据并友好地展示。
```

### 对话示例

```
用户: 帮我查一下技术部有哪些人
Bot: [调用 get_users_by_department API]
     技术部目前有以下员工:
     1. 张三 - zhangsan@example.com
     2. 王五 - wangwu@example.com

用户: 现在有哪些库存预警?
Bot: [调用 get_low_stock_alerts API]
     当前有2个商品库存不足:
     1. 显示器 - 当前库存8件，低于最小库存20件
     2. 耳机 - 当前库存15件，低于最小库存30件
```

## 测试流程

1. 在Coze预览界面测试对话
2. 确认API调用正常
3. 发布Bot到飞书/微信等渠道

## 常见问题

Q: API调用失败?
A: 检查魔塔服务是否正常运行，确认URL配置正确

Q: 响应超时?
A: 魔塔免费版可能有冷启动延迟，等待几秒后重试

Q: 如何调试?
A: 在Coze的"调试"面板查看API请求和响应详情
