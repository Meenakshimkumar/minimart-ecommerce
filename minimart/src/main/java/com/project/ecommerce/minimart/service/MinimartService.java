package com.project.ecommerce.minimart.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.project.ecommerce.minimart.model.*;
import com.project.ecommerce.minimart.repository.*;


@Service
public class MinimartService {
	@Autowired
	private ProductRepository productRepo;
	
	@Autowired
	private CustomerRepository customerRepo;
	
	@Autowired
	private PurchaseRepository purchaseRepo;

	public String addProduct(Product product) {
		double price = product.getPrice();
		int quantity = product.getQuantity();
		String productName = product.getName();
		
		if (price <= 0 || quantity<0) {
			return ("Invalid Product!!");
		}
		
		if(productRepo.findByNameIgnoreCase(productName).isPresent()) {
			return "Product Already Exists!!";
		}
		
		productRepo.save(product);
		return ("Product Added Successfully!!");
	}

	public String  addCustomer(Customer customer) {
		if (customer.getName() == null || customer.getName().isEmpty()) {
			return ("Invalid Customer!!");
		}

		
		if (customerRepo.findByNameIgnoreCase(customer.getName()).isPresent()) {
			return "Customer Already Exists!!";
		}

		customerRepo.save(customer);

		return ("Customer Added Successfully!!");
	}
	
	@Transactional
	public String buyProducts(String customerName, String productName, int quantity) {
		if (quantity <=0) {
			return ("Invalid Quantity!!");
		}

		Optional<Customer> customerOpt = customerRepo.findByNameIgnoreCase(customerName);
		if (customerOpt.isEmpty()) {
			return "Customer Not Found!!";
		}
		
		Optional<Product> productOpt = productRepo.findByNameIgnoreCase(productName);
		if (productOpt.isEmpty()) {
			return "Product Not Found!!";
		}
		
		Customer customer = customerOpt.get();
		Product product = productOpt.get();
		
		if(quantity > product.getQuantity()) {
			return ("No Enough Stocks!!");
		}
		
		product.setQuantity(product.getQuantity() - quantity);
		productRepo.save(product);
		
		purchaseRepo.save(new Purchase(customer, product, quantity));
		
		return ("Purchase Successful!!");
	}

/*	Testing of the Transaction
	@Transactional
	public String buyProducts(String customerName, String productName, int quantity) {
		Product product = productRepo.findByNameIgnoreCase(productName)
				.orElseThrow(() -> new ProductNotFoundException(productName));
		
		Customer customer = customerRepo.findByNameIgnoreCase(customerName)
				.orElseThrow(() -> new CustomerNotFoundException(customerName));
		
		
		product.setQuantity(product.getQuantity() - quantity);
		
		productRepo.save(product);
		
		if(true) {
			throw new RuntimeException("Testing rollback");
		}
		
		purchaseRepo.save(new Purchase(customer, product, quantity));
		
		return "Success";
	}
*/
	
	public List<Product> listAllProducts() {
		return productRepo.findAll();
	}
	
	public List<Customer> listAllCustomers() {
		return customerRepo.findAll();
	}
	
	public List<Purchase> listAllPurchases() {
		return purchaseRepo.findAll();
	}

	public List<Product>  listProductByCategory(String category) {
		return productRepo.findByCategoryContainingIgnoreCase(category);
	}

	public List<Customer>  listCustomerByName(String name) {
		return customerRepo.findByNameContainingIgnoreCase(name);
	}

	public List<Purchase> listCustomersHistory(String name) {
		return purchaseRepo.findAll()
				.stream()
				.filter(pur -> pur.getCustomer().getName().toLowerCase().contains(name.toLowerCase()))
				.toList();
	}

}
