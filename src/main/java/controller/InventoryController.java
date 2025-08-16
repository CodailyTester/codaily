// Controller
package controller;

import com.glucohealth.inventory.entity.InventoryItem;
import com.glucohealth.inventory.service.InventoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import com.example.inventory.dto.ChangeRequest;
import com.example.inventory.dto.CreateItemRequest;
import com.example.inventory.dto.SetQuantityRequest;
import com.example.inventory.entity.InventoryItem;
import com.example.inventory.service.InventoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/inventory")
@RequiredArgsConstructor
public class InventoryController {

    private final InventoryService service;

    @PostMapping
    public ResponseEntity<InventoryItem> create(@RequestBody CreateItemRequest req) {
        return ResponseEntity.ok(service.create(req.getName(), req.getQuantity()));
    }

    @PutMapping("/{id}/quantity")
    public ResponseEntity<InventoryItem> setQuantity(@PathVariable Long id, @RequestBody SetQuantityRequest req) {
        return ResponseEntity.ok(service.setQuantity(id, req.getQuantity()));
    }

    @PostMapping("/{id}/add")
    public ResponseEntity<InventoryItem> add(@PathVariable Long id, @RequestBody ChangeRequest req) {
        return ResponseEntity.ok(service.add(id, req.getDelta()));
    }

    @PostMapping("/{id}/remove")
    public ResponseEntity<InventoryItem> remove(@PathVariable Long id, @RequestBody ChangeRequest req) {
        return ResponseEntity.ok(service.remove(id, req.getDelta()));
    }

    @GetMapping
    public ResponseEntity<List<InventoryItem>> list() {
        return ResponseEntity.ok(service.list());
    }
}