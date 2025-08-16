// Controller
package com.glucohealth.inventory.controller;

import com.glucohealth.inventory.entity.InventoryItem;
import com.glucohealth.inventory.service.InventoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/inventory")
@RequiredArgsConstructor
public class InventoryController {

    private final InventoryService inventoryService;

    @PostMapping
    public ResponseEntity<InventoryItem> createItem(
            @RequestParam String name,
            @RequestParam int quantity,
            @RequestParam String unit
    ) {
        return ResponseEntity.ok(inventoryService.createItem(name, quantity, unit));
    }

    @GetMapping
    public ResponseEntity<List<InventoryItem>> getAllItems() {
        return ResponseEntity.ok(inventoryService.getAllItems());
    }

    @PostMapping("/{id}/add")
    public ResponseEntity<InventoryItem> addStock(
            @PathVariable Long id,
            @RequestParam int count
    ) {
        return ResponseEntity.ok(inventoryService.addStock(id, count));
    }

    @PostMapping("/{id}/remove")
    public ResponseEntity<InventoryItem> removeStock(
            @PathVariable Long id,
            @RequestParam int count
    ) {
        return ResponseEntity.ok(inventoryService.removeStock(id, count));
    }
}
