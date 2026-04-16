package com.project.ecommerce.minimart.exception;

@SuppressWarnings("serial")
public class CustomerAlreadyExistsException extends RuntimeException{
	private final String customerName;
	
	public CustomerAlreadyExistsException(String customerName) {
		super("Customer already exists: " + customerName);
		this.customerName = customerName;
	}
	
	public String getCustomerName() {
		return customerName;
	}
}
