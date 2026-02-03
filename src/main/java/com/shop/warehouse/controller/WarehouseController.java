package com.shop.warehouse.controller;

import com.shop.warehouse.model.Item;
import com.shop.warehouse.service.WarehouseService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/warehouse")
@RequiredArgsConstructor
public class WarehouseController {
    private final WarehouseService warehouseService;

    @GetMapping("/items")
    public List<Item> getAll() {
        return warehouseService.getAllItems();
    }

    @PostMapping("/items")
    public Item create(@RequestBody Item item) {
        return warehouseService.createItem(item);
    }

    @DeleteMapping("/items/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        warehouseService.deleteItem(id);
        return ResponseEntity.ok().build();
    }

    @PutMapping("/items/{id}")
    public ResponseEntity<Item> updateItem(@PathVariable Long id, @RequestBody Item itemDetails) {
        try {
            Item updatedItem = warehouseService.updateItem(id, itemDetails);
            return ResponseEntity.ok(updatedItem);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @PostMapping("/sell/{variantId}")
    public ResponseEntity<String> sell(@PathVariable Long variantId, @RequestParam int qty) {
        try {
            warehouseService.processSale(variantId, qty);
            return ResponseEntity.ok("Successful sales results");
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
}