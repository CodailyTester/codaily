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

    @Transactional
    public InventoryItem create(String name, int quantity) {
        InventoryItem item = InventoryItem.builder()
                .name(name)
                .quantity(0)
                .status(com.example.domain.ProductStatus.ON_SALE)
                .build();
        item.setQuantityAndSyncStatus(quantity);
        return repository.save(item);
    }

    // ✅ 체크리스트: "상품 재고 수량 변경 시 데이터베이스 업데이트"
    @Transactional
    public InventoryItem setQuantity(Long id, int quantity) {
        InventoryItem item = repository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Item not found: " + id));
        item.setQuantityAndSyncStatus(quantity);
        // JPA 더티체킹으로 DB 반영
        return item;
    }

    @Transactional
    public InventoryItem add(Long id, int delta) {
        InventoryItem item = repository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Item not found: " + id));
        item.addStock(delta);
        return item;
    }

    @Transactional
    public InventoryItem remove(Long id, int delta) {
        InventoryItem item = repository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Item not found: " + id));
        item.removeStock(delta);
        return item;
    }

    @Transactional(readOnly = true)
    public List<InventoryItem> list() {
        return repository.findAll();
    }
}