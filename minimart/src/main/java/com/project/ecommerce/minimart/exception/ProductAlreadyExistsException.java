package com.project.ecommerce.minimart.exception;

@SuppressWarnings("serial")
public class ProductAlreadyExistsException extends RuntimeException{
private final String productName;
	
	public ProductAlreadyExistsException(String productName) {
		super("Product already exist: " + productName);
		this.productName = productName;
	}
	
	public String getProductName() {
		return productName;
	}

}
