/**
 * HTTP测试服务器
 * 提供Web界面测试MCP工具功能
 */

import express from 'express';
import cors from 'cors';
import { userApi, orderApi, inventoryApi, BASE_URL } from './rest-client.js';

const app = express();
app.use(cors());
app.use(express.json());

// 工具处理映射
const toolHandlers = {
    get_all_users: () => userApi.getAll(),
    get_user_by_id: ({ id }) => userApi.getById(id),
    get_users_by_department: ({ department }) => userApi.getByDepartment(department),
    create_user: (args) => userApi.create(args),
    get_all_orders: () => orderApi.getAll(),
    get_order_by_id: ({ id }) => orderApi.getById(id),
    get_orders_by_status: ({ status }) => orderApi.getByStatus(status),
    get_order_statistics: () => orderApi.getStatistics(),
    get_all_inventory: () => inventoryApi.getAll(),
    get_inventory_by_warehouse: ({ warehouse }) => inventoryApi.getByWarehouse(warehouse),
    get_low_stock_alerts: () => inventoryApi.getLowStockAlerts()
};

// MCP工具调用端点
app.post('/mcp/call', async (req, res) => {
    const { tool, arguments: args } = req.body;
    const handler = toolHandlers[tool];
    
    if (!handler) {
        return res.status(400).json({ error: `未知工具: ${tool}` });
    }
    
    try {
        const result = await handler(args || {});
        res.json({ success: true, data: result });
    } catch (error) {
        res.status(500).json({ error: error.message });
    }
});

// 获取工具列表
app.get('/mcp/tools', (req, res) => {
    res.json(Object.keys(toolHandlers));
});

// 健康检查
app.get('/health', (req, res) => {
    res.json({ status: 'ok', restApiUrl: BASE_URL });
});

// Web测试界面
app.get('/', (req, res) => {
    res.send(`<!DOCTYPE html>
<html><head><meta charset="UTF-8"><title>MCP工具测试</title>
<style>
body{font-family:Arial,sans-serif;max-width:900px;margin:0 auto;padding:20px;background:#f5f5f5}
h1{color:#333}
.card{background:white;padding:20px;border-radius:8px;margin:15px 0;box-shadow:0 2px 4px rgba(0,0,0,0.1)}
select,input,button{padding:10px;margin:5px;border:1px solid #ddd;border-radius:4px}
button{background:#007bff;color:white;cursor:pointer;border:none}
button:hover{background:#0056b3}
pre{background:#f8f9fa;padding:15px;border-radius:4px;overflow-x:auto;max-height:400px}
.tools{display:grid;grid-template-columns:repeat(auto-fill,minmax(200px,1fr));gap:10px}
.tool-btn{background:#28a745;font-size:12px}
</style></head>
<body>
<h1>🔧 MCP工具测试界面</h1>
<div class="card">
<h3>快速测试</h3>
<div class="tools">
<button class="tool-btn" onclick="call('get_all_users')">获取所有用户</button>
<button class="tool-btn" onclick="call('get_all_orders')">获取所有订单</button>
<button class="tool-btn" onclick="call('get_all_inventory')">获取所有库存</button>
<button class="tool-btn" onclick="call('get_order_statistics')">订单统计</button>
<button class="tool-btn" onclick="call('get_low_stock_alerts')">库存预警</button>
</div>
</div>
<div class="card">
<h3>自定义调用</h3>
<select id="tool">
<option value="get_all_users">get_all_users</option>
<option value="get_user_by_id">get_user_by_id</option>
<option value="get_users_by_department">get_users_by_department</option>
<option value="get_all_orders">get_all_orders</option>
<option value="get_order_by_id">get_order_by_id</option>
<option value="get_orders_by_status">get_orders_by_status</option>
<option value="get_order_statistics">get_order_statistics</option>
<option value="get_all_inventory">get_all_inventory</option>
<option value="get_inventory_by_warehouse">get_inventory_by_warehouse</option>
<option value="get_low_stock_alerts">get_low_stock_alerts</option>
</select>
<input id="args" placeholder='参数JSON，如: {"id":1}' style="width:300px">
<button onclick="callCustom()">调用</button>
</div>
<div class="card"><h3>结果</h3><pre id="result">点击按钮测试...</pre></div>
<script>
async function call(tool, args={}) {
    document.getElementById('result').textContent = '加载中...';
    try {
        const res = await fetch('/mcp/call', {
            method: 'POST',
            headers: {'Content-Type': 'application/json'},
            body: JSON.stringify({tool, arguments: args})
        });
        const data = await res.json();
        document.getElementById('result').textContent = JSON.stringify(data, null, 2);
    } catch(e) {
        document.getElementById('result').textContent = '错误: ' + e.message;
    }
}
function callCustom() {
    const tool = document.getElementById('tool').value;
    let args = {};
    try { args = JSON.parse(document.getElementById('args').value || '{}'); } catch(e) {}
    call(tool, args);
}
</script>
</body></html>`);
});

const PORT = process.env.PORT || 3001;
app.listen(PORT, () => {
    console.log(`HTTP测试服务器运行在 http://localhost:${PORT}`);
    console.log(`RESTful API地址: ${BASE_URL}`);
});
