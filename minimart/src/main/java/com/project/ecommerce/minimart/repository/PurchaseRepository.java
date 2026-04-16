package com.project.ecommerce.minimart.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.project.ecommerce.minimart.model.Purchase;

public interface PurchaseRepository extends JpaRepository<Purchase, Integer> {
}
