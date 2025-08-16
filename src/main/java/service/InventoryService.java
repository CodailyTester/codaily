// Service
package com.glucohealth.inventory.service;

import com.glucohealth.inventory.entity.InventoryItem;
import com.glucohealth.inventory.repository.InventoryItemRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class InventoryService {

    private final InventoryItemRepository repository;

    public InventoryItem createItem(String name, int quantity, String unit) {
        InventoryItem item = InventoryItem.builder()
                .name(name)
                .quantity(quantity)
                .unit(unit)
                .build();
        return repository.save(item);
    }

    public List<InventoryItem> getAllItems() {
        return repository.findAll();
    }

    public InventoryItem addStock(Long id, int count) {
        InventoryItem item = repository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Item not found"));
        item.addStock(count);
        return repository.save(item);
    }

    public InventoryItem removeStock(Long id, int count) {
        InventoryItem item = repository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Item not found"));
        item.removeStock(count);
        return repository.save(item);
    }
}
