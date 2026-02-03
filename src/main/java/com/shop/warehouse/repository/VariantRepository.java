package com.shop.warehouse.repository;

import com.shop.warehouse.model.Variant;
import org.springframework.data.jpa.repository.JpaRepository;

public interface VariantRepository extends JpaRepository<Variant, Long> {}
