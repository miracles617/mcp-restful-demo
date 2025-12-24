/**
 * RESTful服务连通性测试
 */

import { userApi, orderApi, inventoryApi, BASE_URL } from './rest-client.js';

console.log(`\n🔍 测试RESTful服务连通性`);
console.log(`API地址: ${BASE_URL}\n`);

async function test(name, fn) {
    try {
        const result = await fn();
        console.log(`✅ ${name}: 成功 (${Array.isArray(result) ? result.length + '条记录' : 'OK'})`);
        return true;
    } catch (error) {
        console.log(`❌ ${name}: 失败 - ${error.message}`);
        return false;
    }
}

async function runTests() {
    const results = await Promise.all([
        test('获取所有用户', () => userApi.getAll()),
        test('获取所有订单', () => orderApi.getAll()),
        test('获取订单统计', () => orderApi.getStatistics()),
        test('获取所有库存', () => inventoryApi.getAll()),
        test('获取库存预警', () => inventoryApi.getLowStockAlerts())
    ]);
    
    const passed = results.filter(r => r).length;
    console.log(`\n📊 测试结果: ${passed}/${results.length} 通过`);
    
    if (passed === 0) {
        console.log('\n💡 提示: 请确保Spring Boot服务已启动 (mvn spring-boot:run)');
    }
}

runTests();
