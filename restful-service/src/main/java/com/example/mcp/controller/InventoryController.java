package com.example.mcp.controller;

import com.example.mcp.dto.InventoryDTO;
import com.example.mcp.service.InventoryService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/inventory")
@RequiredArgsConstructor
@Tag(name = "库存管理", description = "库存查询和预警接口")
@CrossOrigin(origins = "*")
public class InventoryController {
    private final InventoryService inventoryService;
    
    @GetMapping
    @Operation(summary = "获取所有库存", description = "返回所有库存记录")
    public ResponseEntity<List<InventoryDTO>> getAllInventory() {
        return ResponseEntity.ok(inventoryService.getAllInventory());
    }
    
    @GetMapping("/{id}")
    @Operation(summary = "根据ID获取库存", description = "根据ID获取库存详情")
    public ResponseEntity<InventoryDTO> getInventoryById(@PathVariable Long id) {
        InventoryDTO inv = inventoryService.getInventoryById(id);
        return inv != null ? ResponseEntity.ok(inv) : ResponseEntity.notFound().build();
    }
    
    @GetMapping("/warehouse/{warehouse}")
    @Operation(summary = "根据仓库获取库存", description = "获取指定仓库的库存")
    public ResponseEntity<List<InventoryDTO>> getByWarehouse(@PathVariable String warehouse) {
        return ResponseEntity.ok(inventoryService.getInventoryByWarehouse(warehouse));
    }
    
    @GetMapping("/alerts")
    @Operation(summary = "获取库存预警", description = "获取低库存预警列表")
    public ResponseEntity<List<InventoryDTO>> getLowStockAlerts() {
        return ResponseEntity.ok(inventoryService.getLowStockAlerts());
    }
    
    @PatchMapping("/{id}/stock")
    @Operation(summary = "更新库存数量", description = "更新指定商品的库存数量")
    public ResponseEntity<InventoryDTO> updateStock(@PathVariable Long id, @RequestParam Integer quantity) {
        InventoryDTO inv = inventoryService.updateStock(id, quantity);
        return inv != null ? ResponseEntity.ok(inv) : ResponseEntity.notFound().build();
    }
}
