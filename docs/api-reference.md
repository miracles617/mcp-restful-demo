# API接口文档

## 基础信息

- 本地地址: `http://localhost:8080`
- 云端地址: `https://your-app.modelscope.cn` (魔塔部署后)
- Swagger UI: `/swagger-ui.html`

## 用户管理 API

### 获取所有用户
```
GET /api/users
```

### 根据ID获取用户
```
GET /api/users/{id}
```

### 根据部门获取用户
```
GET /api/users/department/{department}
```

### 创建用户
```
POST /api/users
Content-Type: application/json

{
  "username": "用户名",
  "email": "email@example.com",
  "department": "部门",
  "phone": "手机号"
}
```

## 订单管理 API

### 获取所有订单
```
GET /api/orders
```

### 根据ID获取订单
```
GET /api/orders/{id}
```

### 根据状态获取订单
```
GET /api/orders/status/{status}
```
状态值: PENDING, CONFIRMED, SHIPPED, DELIVERED, CANCELLED

### 获取订单统计
```
GET /api/orders/statistics
```

## 库存管理 API

### 获取所有库存
```
GET /api/inventory
```

### 根据仓库获取库存
```
GET /api/inventory/warehouse/{warehouse}
```

### 获取库存预警
```
GET /api/inventory/alerts
```

## MCP工具映射

| RESTful接口 | MCP工具名 |
|------------|----------|
| GET /api/users | get_all_users |
| GET /api/users/{id} | get_user_by_id |
| GET /api/users/department/{dept} | get_users_by_department |
| GET /api/orders | get_all_orders |
| GET /api/orders/{id} | get_order_by_id |
| GET /api/orders/status/{status} | get_orders_by_status |
| GET /api/orders/statistics | get_order_statistics |
| GET /api/inventory | get_all_inventory |
| GET /api/inventory/warehouse/{wh} | get_inventory_by_warehouse |
| GET /api/inventory/alerts | get_low_stock_alerts |
