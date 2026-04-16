package com.project.ecommerce.minimart.model;

import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.*;

@Entity
public class Customer {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer id;
	
	private String name;
	private String phoneNo;
	
	@OneToMany(mappedBy = "customer")
	@JsonIgnore
	private List<Purchase> purchases = new ArrayList<>();

	public Customer() {}
	
	public Customer(String customerName,  String phoneNo) {
		this.name = customerName;
		this.phoneNo = phoneNo;
	}

	public String getName() {
		return name;
	}

	public Integer getId() {
		return id;
	}

	public String getPhoneNo() {
		return phoneNo;
	}
}
