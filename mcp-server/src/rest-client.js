/**
 * RESTful API 客户端
 * 封装对Spring Boot后端服务的HTTP调用
 */

import fetch from 'node-fetch';

// 支持本地和云端部署的基础URL配置
const BASE_URL = process.env.REST_API_URL || 'http://localhost:8080';

async function request(endpoint, options = {}) {
    const url = `${BASE_URL}${endpoint}`;
    const config = {
        headers: { 'Content-Type': 'application/json' },
        ...options
    };
    
    try {
        const response = await fetch(url, config);
        if (!response.ok) {
            throw new Error(`HTTP ${response.status}: ${response.statusText}`);
        }
        return await response.json();
    } catch (error) {
        console.error(`API请求失败: ${url}`, error.message);
        throw error;
    }
}

// 用户管理API
export const userApi = {
    getAll: () => request('/api/users'),
    getById: (id) => request(`/api/users/${id}`),
    getByDepartment: (dept) => request(`/api/users/department/${encodeURIComponent(dept)}`),
    create: (data) => request('/api/users', { method: 'POST', body: JSON.stringify(data) }),
    update: (id, data) => request(`/api/users/${id}`, { method: 'PUT', body: JSON.stringify(data) }),
    delete: (id) => request(`/api/users/${id}`, { method: 'DELETE' })
};

// 订单管理API
export const orderApi = {
    getAll: () => request('/api/orders'),
    getById: (id) => request(`/api/orders/${id}`),
    getByStatus: (status) => request(`/api/orders/status/${status}`),
    getStatistics: () => request('/api/orders/statistics'),
    create: (data) => request('/api/orders', { method: 'POST', body: JSON.stringify(data) }),
    updateStatus: (id, status) => request(`/api/orders/${id}/status?status=${status}`, { method: 'PATCH' })
};

// 库存管理API
export const inventoryApi = {
    getAll: () => request('/api/inventory'),
    getById: (id) => request(`/api/inventory/${id}`),
    getByWarehouse: (warehouse) => request(`/api/inventory/warehouse/${encodeURIComponent(warehouse)}`),
    getLowStockAlerts: () => request('/api/inventory/alerts'),
    updateStock: (id, quantity) => request(`/api/inventory/${id}/stock?quantity=${quantity}`, { method: 'PATCH' })
};

export { BASE_URL };
