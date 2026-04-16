package com.project.ecommerce.minimart.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import com.project.ecommerce.minimart.model.Customer;

public interface CustomerRepository extends JpaRepository<Customer, Integer> {
	Optional<Customer> findByNameIgnoreCase(String name);
	List<Customer> findByNameContainingIgnoreCase(String name);
}
