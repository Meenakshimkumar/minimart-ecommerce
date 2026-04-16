package com.project.ecommerce.minimart.model;

import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.*;
@Entity
public class Product {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer id;
	
	private String name;
	private String category;
	private double price;
	private int quantity;
	
	@OneToMany(mappedBy = "product")
	@JsonIgnore
	private List<Purchase> purchases = new ArrayList<>();

	
	public Product() {}
	
	public Product(String productName, String category, double price, int quantity) {
		this.name = productName;
		this.category = category;
		this.price = price;
		this.quantity = quantity;
	}

	public Integer getId() {
		return id;
	}

	public String getName() {
		return name;
	}

	public String getCategory() {
		return category;
	}

	public double getPrice() {
		return price;
	}
	
	public int getQuantity() {
		return quantity;
	}

	public void setQuantity(int quantity) {
		this.quantity = quantity;
	}
	
}
