package com.project.ecommerce.minimart.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import com.project.ecommerce.minimart.model.Product;

public interface ProductRepository extends JpaRepository<Product, Integer> {
	Optional<Product> findByNameIgnoreCase(String name);
	List<Product> findByCategoryContainingIgnoreCase(String category);
	List<Product> findByNameContainingIgnoreCase(String name);
}
