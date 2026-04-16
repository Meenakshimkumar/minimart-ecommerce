package com.project.ecommerce.minimart.model;

import java.time.LocalDate;

import jakarta.persistence.*;

@Entity
public class Purchase {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer id;
	
	@ManyToOne
	private Customer customer;
	
	@ManyToOne
	private Product product;
	
	private int quantity;
	private LocalDate purchaseDate;
	
	public Purchase() {}
	
	public Purchase(Customer customer, Product product, int quantity) {
		this.customer = customer;
		this.product = product;
		this.quantity = quantity;
		
		this.purchaseDate = LocalDate.now();
	}

	public Customer getCustomer() {
		return customer;
	}

	public Product getProduct() {
		return product;
	}

	public int getQuantity() {
		return quantity;
	}

	public LocalDate getPurchaseDate() {
		return purchaseDate;
	}
	
}
