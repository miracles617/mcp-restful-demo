package com.example.mcp.service;

import com.example.mcp.dto.InventoryDTO;
import com.example.mcp.entity.Inventory;
import com.example.mcp.repository.InventoryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class InventoryService {
    private final InventoryRepository inventoryRepository;
    
    public List<InventoryDTO> getAllInventory() {
        return inventoryRepository.findAll().stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }
    
    public InventoryDTO getInventoryById(Long id) {
        return inventoryRepository.findById(id)
                .map(this::toDTO)
                .orElse(null);
    }
    
    public List<InventoryDTO> getInventoryByWarehouse(String warehouse) {
        return inventoryRepository.findByWarehouse(warehouse).stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }
    
    public List<InventoryDTO> getLowStockAlerts() {
        return inventoryRepository.findLowStockItems().stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }
    
    public InventoryDTO updateStock(Long id, Integer quantity) {
        return inventoryRepository.findById(id)
                .map(inv -> {
                    inv.setQuantity(quantity);
                    return toDTO(inventoryRepository.save(inv));
                })
                .orElse(null);
    }
    
    private InventoryDTO toDTO(Inventory inv) {
        return new InventoryDTO(
            inv.getId(),
            inv.getProductCode(),
            inv.getProductName(),
            inv.getQuantity(),
            inv.getMinStock(),
            inv.getWarehouse(),
            inv.isLowStock()
        );
    }
}
