package com.example.mcp.controller;

import com.example.mcp.dto.OrderDTO;
import com.example.mcp.dto.OrderStatisticsDTO;
import com.example.mcp.service.OrderService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/orders")
@RequiredArgsConstructor
@Tag(name = "订单管理", description = "订单查询和管理接口")
@CrossOrigin(origins = "*")
public class OrderController {
    private final OrderService orderService;
    
    @GetMapping
    @Operation(summary = "获取所有订单", description = "返回系统中所有订单列表")
    public ResponseEntity<List<OrderDTO>> getAllOrders() {
        return ResponseEntity.ok(orderService.getAllOrders());
    }
    
    @GetMapping("/{id}")
    @Operation(summary = "根据ID获取订单", description = "根据订单ID获取订单详情")
    public ResponseEntity<OrderDTO> getOrderById(@PathVariable Long id) {
        OrderDTO order = orderService.getOrderById(id);
        return order != null ? ResponseEntity.ok(order) : ResponseEntity.notFound().build();
    }
    
    @GetMapping("/status/{status}")
    @Operation(summary = "根据状态获取订单", description = "获取指定状态的所有订单")
    public ResponseEntity<List<OrderDTO>> getOrdersByStatus(@PathVariable String status) {
        return ResponseEntity.ok(orderService.getOrdersByStatus(status));
    }
    
    @GetMapping("/statistics")
    @Operation(summary = "获取订单统计", description = "获取订单统计信息")
    public ResponseEntity<OrderStatisticsDTO> getStatistics() {
        return ResponseEntity.ok(orderService.getStatistics());
    }
    
    @PostMapping
    @Operation(summary = "创建订单", description = "创建新订单")
    public ResponseEntity<OrderDTO> createOrder(@RequestBody OrderDTO dto) {
        return ResponseEntity.ok(orderService.createOrder(dto));
    }
    
    @PatchMapping("/{id}/status")
    @Operation(summary = "更新订单状态", description = "更新订单状态")
    public ResponseEntity<OrderDTO> updateStatus(@PathVariable Long id, @RequestParam String status) {
        OrderDTO order = orderService.updateOrderStatus(id, status);
        return order != null ? ResponseEntity.ok(order) : ResponseEntity.notFound().build();
    }
}
