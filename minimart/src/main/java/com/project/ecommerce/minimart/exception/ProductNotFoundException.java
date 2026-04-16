package com.project.ecommerce.minimart.exception;

@SuppressWarnings("serial")
public class ProductNotFoundException extends RuntimeException {
	private final String productName;
	
	public ProductNotFoundException(String productName) {
		super("Product not found: " + productName);
		this.productName = productName;
	}
	
	public String getProductName() {
		return productName;
	}
	
}
