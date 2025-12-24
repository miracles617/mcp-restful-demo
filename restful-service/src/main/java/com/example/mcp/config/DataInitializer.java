package com.example.mcp.config;

import com.example.mcp.entity.*;
import com.example.mcp.entity.Order.OrderStatus;
import com.example.mcp.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import java.math.BigDecimal;

@Component
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {
    private final UserRepository userRepository;
    private final OrderRepository orderRepository;
    private final InventoryRepository inventoryRepository;
    
    @Override
    public void run(String... args) {
        initUsers();
        initOrders();
        initInventory();
    }
    
    private void initUsers() {
        userRepository.save(createUser("张三", "zhangsan@example.com", "技术部", "13800138001"));
        userRepository.save(createUser("李四", "lisi@example.com", "销售部", "13800138002"));
        userRepository.save(createUser("王五", "wangwu@example.com", "技术部", "13800138003"));
        userRepository.save(createUser("赵六", "zhaoliu@example.com", "财务部", "13800138004"));
        userRepository.save(createUser("钱七", "qianqi@example.com", "销售部", "13800138005"));
    }
    
    private void initOrders() {
        orderRepository.save(createOrder("ORD001", 1L, "笔记本电脑", 2, new BigDecimal("15999.00"), OrderStatus.DELIVERED));
        orderRepository.save(createOrder("ORD002", 2L, "机械键盘", 5, new BigDecimal("2499.00"), OrderStatus.SHIPPED));
        orderRepository.save(createOrder("ORD003", 1L, "显示器", 1, new BigDecimal("3299.00"), OrderStatus.CONFIRMED));
        orderRepository.save(createOrder("ORD004", 3L, "鼠标", 10, new BigDecimal("599.00"), OrderStatus.PENDING));
        orderRepository.save(createOrder("ORD005", 4L, "耳机", 3, new BigDecimal("1299.00"), OrderStatus.CANCELLED));
    }
    
    private void initInventory() {
        inventoryRepository.save(createInventory("SKU001", "笔记本电脑", 50, 10, "北京仓"));
        inventoryRepository.save(createInventory("SKU002", "机械键盘", 200, 50, "上海仓"));
        inventoryRepository.save(createInventory("SKU003", "显示器", 8, 20, "北京仓"));
        inventoryRepository.save(createInventory("SKU004", "鼠标", 500, 100, "广州仓"));
        inventoryRepository.save(createInventory("SKU005", "耳机", 15, 30, "上海仓"));
    }
    
    private User createUser(String username, String email, String dept, String phone) {
        User user = new User();
        user.setUsername(username);
        user.setEmail(email);
        user.setDepartment(dept);
        user.setPhone(phone);
        return user;
    }
    
    private Order createOrder(String orderNo, Long userId, String product, int qty, BigDecimal amount, OrderStatus status) {
        Order order = new Order();
        order.setOrderNo(orderNo);
        order.setUserId(userId);
        order.setProductName(product);
        order.setQuantity(qty);
        order.setAmount(amount);
        order.setStatus(status);
        return order;
    }
    
    private Inventory createInventory(String code, String name, int qty, int minStock, String warehouse) {
        Inventory inv = new Inventory();
        inv.setProductCode(code);
        inv.setProductName(name);
        inv.setQuantity(qty);
        inv.setMinStock(minStock);
        inv.setWarehouse(warehouse);
        return inv;
    }
}
