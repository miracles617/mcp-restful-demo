package com.example.mcp.service;

import com.example.mcp.dto.OrderDTO;
import com.example.mcp.dto.OrderStatisticsDTO;
import com.example.mcp.entity.Order;
import com.example.mcp.entity.Order.OrderStatus;
import com.example.mcp.repository.OrderRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class OrderService {
    private final OrderRepository orderRepository;
    
    public List<OrderDTO> getAllOrders() {
        return orderRepository.findAll().stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }
    
    public OrderDTO getOrderById(Long id) {
        return orderRepository.findById(id)
                .map(this::toDTO)
                .orElse(null);
    }
    
    public List<OrderDTO> getOrdersByStatus(String status) {
        OrderStatus orderStatus = OrderStatus.valueOf(status.toUpperCase());
        return orderRepository.findByStatus(orderStatus).stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }
    
    public OrderStatisticsDTO getStatistics() {
        OrderStatisticsDTO stats = new OrderStatisticsDTO();
        stats.setTotalOrders(orderRepository.count());
        stats.setPendingOrders(orderRepository.countByStatus(OrderStatus.PENDING));
        stats.setConfirmedOrders(orderRepository.countByStatus(OrderStatus.CONFIRMED));
        stats.setShippedOrders(orderRepository.countByStatus(OrderStatus.SHIPPED));
        stats.setDeliveredOrders(orderRepository.countByStatus(OrderStatus.DELIVERED));
        stats.setCancelledOrders(orderRepository.countByStatus(OrderStatus.CANCELLED));
        stats.setTotalAmount(orderRepository.getTotalAmount());
        return stats;
    }
    
    public OrderDTO createOrder(OrderDTO dto) {
        Order order = new Order();
        order.setOrderNo(dto.getOrderNo());
        order.setUserId(dto.getUserId());
        order.setProductName(dto.getProductName());
        order.setQuantity(dto.getQuantity());
        order.setAmount(dto.getAmount());
        order.setStatus(OrderStatus.valueOf(dto.getStatus().toUpperCase()));
        return toDTO(orderRepository.save(order));
    }
    
    public OrderDTO updateOrderStatus(Long id, String status) {
        return orderRepository.findById(id)
                .map(order -> {
                    order.setStatus(OrderStatus.valueOf(status.toUpperCase()));
                    return toDTO(orderRepository.save(order));
                })
                .orElse(null);
    }
    
    private OrderDTO toDTO(Order order) {
        return new OrderDTO(
            order.getId(),
            order.getOrderNo(),
            order.getUserId(),
            order.getProductName(),
            order.getQuantity(),
            order.getAmount(),
            order.getStatus().name()
        );
    }
}
