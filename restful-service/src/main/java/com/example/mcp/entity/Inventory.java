package com.example.mcp.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import java.time.LocalDateTime;

@Entity
@Table(name = "inventory")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Inventory {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(name = "product_code", nullable = false)
    private String productCode;
    
    @Column(name = "product_name")
    private String productName;
    
    private Integer quantity;
    
    @Column(name = "min_stock")
    private Integer minStock;
    
    private String warehouse;
    
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;
    
    @PrePersist
    @PreUpdate
    protected void onUpdate() {
        updatedAt = LocalDateTime.now();
    }
    
    public boolean isLowStock() {
        return quantity != null && minStock != null && quantity <= minStock;
    }
}
