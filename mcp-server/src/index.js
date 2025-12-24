#!/usr/bin/env node
/**
 * MCP服务器主入口
 * 将RESTful API封装为MCP工具供AI智能体调用
 */

import { Server } from '@modelcontextprotocol/sdk/server/index.js';
import { StdioServerTransport } from '@modelcontextprotocol/sdk/server/stdio.js';
import { CallToolRequestSchema, ListToolsRequestSchema } from '@modelcontextprotocol/sdk/types.js';
import { userApi, orderApi, inventoryApi } from './rest-client.js';

// MCP工具定义
const TOOLS = [
    {
        name: 'get_all_users',
        description: '获取所有用户列表',
        inputSchema: { type: 'object', properties: {}, required: [] }
    },
    {
        name: 'get_user_by_id',
        description: '根据ID获取用户信息',
        inputSchema: {
            type: 'object',
            properties: { id: { type: 'number', description: '用户ID' } },
            required: ['id']
        }
    },
    {
        name: 'get_users_by_department',
        description: '获取指定部门的用户列表',
        inputSchema: {
            type: 'object',
            properties: { department: { type: 'string', description: '部门名称' } },
            required: ['department']
        }
    },
    {
        name: 'create_user',
        description: '创建新用户',
        inputSchema: {
            type: 'object',
            properties: {
                username: { type: 'string', description: '用户名' },
                email: { type: 'string', description: '邮箱' },
                department: { type: 'string', description: '部门' },
                phone: { type: 'string', description: '电话' }
            },
            required: ['username', 'email']
        }
    },
    {
        name: 'get_all_orders',
        description: '获取所有订单列表',
        inputSchema: { type: 'object', properties: {}, required: [] }
    },
    {
        name: 'get_order_by_id',
        description: '根据ID获取订单详情',
        inputSchema: {
            type: 'object',
            properties: { id: { type: 'number', description: '订单ID' } },
            required: ['id']
        }
    },
    {
        name: 'get_orders_by_status',
        description: '根据状态获取订单(PENDING/CONFIRMED/SHIPPED/DELIVERED/CANCELLED)',
        inputSchema: {
            type: 'object',
            properties: { status: { type: 'string', description: '订单状态' } },
            required: ['status']
        }
    },
    {
        name: 'get_order_statistics',
        description: '获取订单统计信息',
        inputSchema: { type: 'object', properties: {}, required: [] }
    },
    {
        name: 'get_all_inventory',
        description: '获取所有库存记录',
        inputSchema: { type: 'object', properties: {}, required: [] }
    },
    {
        name: 'get_inventory_by_warehouse',
        description: '获取指定仓库的库存',
        inputSchema: {
            type: 'object',
            properties: { warehouse: { type: 'string', description: '仓库名称' } },
            required: ['warehouse']
        }
    },
    {
        name: 'get_low_stock_alerts',
        description: '获取库存预警列表(库存低于最小库存的商品)',
        inputSchema: { type: 'object', properties: {}, required: [] }
    }
];

// 工具处理函数映射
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

// 创建MCP服务器
const server = new Server(
    { name: 'restful-adapter', version: '1.0.0' },
    { capabilities: { tools: {} } }
);

// 注册工具列表处理器
server.setRequestHandler(ListToolsRequestSchema, async () => ({ tools: TOOLS }));

// 注册工具调用处理器
server.setRequestHandler(CallToolRequestSchema, async (request) => {
    const { name, arguments: args } = request.params;
    const handler = toolHandlers[name];
    
    if (!handler) {
        return { content: [{ type: 'text', text: `未知工具: ${name}` }], isError: true };
    }
    
    try {
        const result = await handler(args || {});
        return { content: [{ type: 'text', text: JSON.stringify(result, null, 2) }] };
    } catch (error) {
        return { content: [{ type: 'text', text: `调用失败: ${error.message}` }], isError: true };
    }
});

// 启动服务器
async function main() {
    const transport = new StdioServerTransport();
    await server.connect(transport);
    console.error('MCP服务器已启动');
}

main().catch(console.error);
