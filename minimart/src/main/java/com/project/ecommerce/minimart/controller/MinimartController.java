package com.project.ecommerce.minimart.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.project.ecommerce.minimart.model.*;
import com.project.ecommerce.minimart.service.MinimartService;

@RestController
@CrossOrigin
public class MinimartController {
	
	@Autowired
	private MinimartService service;
	
	@PostMapping("/product")
	public String addProduct(@RequestBody Product product) {
		return service.addProduct(product);
	}
	
	@PostMapping("/customer")
	public String addCustomer(@RequestBody Customer customer) {
		return service.addCustomer(customer);
	}
	
	@PostMapping("/buy")
	public String buyProduct(@RequestParam String customerName, @RequestParam String productName, @RequestParam int quantity) {
		return service.buyProducts(customerName, productName, quantity);
	}
	
	@GetMapping("/product-list")
	public List<Product> listAllProducts() {
		return service.listAllProducts();
	}
	
	@GetMapping("/customer-list")
	public List<Customer> listAllCustomers() {
		return service.listAllCustomers();
	}
	
	@GetMapping("/customer-purchase")
	public List<Purchase> listAllPurchases() {
		return service.listAllPurchases();
	}
	
	@GetMapping("/product/category")
	public List<Product>  listProductByCategory(@RequestParam String category) {
		return service.listProductByCategory(category);
	}
	
	@GetMapping("/customer/info")
	public List<Customer>  listCustomerByName(@RequestParam String customerName) {
		return service.listCustomerByName(customerName);
	}
	
	@GetMapping("/customer/purchase")
	public List<Purchase>  listCustomersHistory(@RequestParam String customerName) {
		return service.listCustomersHistory(customerName);
	}

}
