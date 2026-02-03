package com.shop.warehouse.service;

import com.shop.warehouse.exception.ResourceNotFoundException;
import com.shop.warehouse.model.Item;
import com.shop.warehouse.model.Variant;
import com.shop.warehouse.repository.ItemRepository;
import com.shop.warehouse.repository.VariantRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class WarehouseService {
    private final ItemRepository itemRepository;
    private final VariantRepository variantRepository;

    // CRUD: Get All Items [cite: 15]
    public List<Item> getAllItems() {
        return itemRepository.findAll();
    }

    // CRUD: Create Item dengan Varian [cite: 15]
    @Transactional
    public Item createItem(Item item) {
        if (item.getVariants() != null) {
            item.getVariants().forEach(v -> v.setItem(item));
        }
        return itemRepository.save(item);
    }

    // CRUD: Delete [cite: 15]
    public void deleteItem(Long id) {
        itemRepository.deleteById(id);
    }

    // Logika Pengurangan Stok & Validasi
    @Transactional
    public void processSale(Long variantId, int quantity) {
        Variant variant = variantRepository.findById(variantId)
                .orElseThrow(() -> new RuntimeException("Variant not found"));

        if (variant.getStock() < quantity) {
            throw new RuntimeException("Stock soldout!  stock: " + variant.getStock());
        }

        variant.setStock(variant.getStock() - quantity);
        variantRepository.save(variant);
    }

    @Transactional
    public Item updateItem(Long id, Item itemDetails) {
        Item existingItem = itemRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Item not found"));

        existingItem.setName(itemDetails.getName());
        existingItem.setDescription(itemDetails.getDescription());

        Map<Long, Variant> existingVariants = existingItem.getVariants().stream()
                .collect(Collectors.toMap(Variant::getId, v -> v));

        List<Variant> updatedVariants = new ArrayList<>();

        for (Variant newVariant : itemDetails.getVariants()) {
            if (newVariant.getId() != null && existingVariants.containsKey(newVariant.getId())) {
                Variant v = existingVariants.get(newVariant.getId());
                v.setName(newVariant.getName());
                v.setPrice(newVariant.getPrice());
                v.setStock(newVariant.getStock());
                updatedVariants.add(v);
            } else {
                newVariant.setItem(existingItem);
                updatedVariants.add(newVariant);
            }
        }


        existingItem.getVariants().clear();
        existingItem.getVariants().addAll(updatedVariants);

        return itemRepository.save(existingItem);
    }
}