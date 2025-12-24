package com.example.mcp.dto;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class InventoryDTO {
    private Long id;
    private String productCode;
    private String productName;
    private Integer quantity;
    private Integer minStock;
    private String warehouse;
    private boolean lowStock;
}
