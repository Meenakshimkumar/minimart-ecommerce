package com.project.ecommerce.minimart.exception;

@SuppressWarnings("serial")
public class CustomerNotFoundException extends RuntimeException{
	private final String customerName;
	
	public CustomerNotFoundException(String customerName) {
		super("Customer not found: " + customerName);
		this.customerName = customerName;
	}
	
	public String getCustomerName() {
		return customerName;
	}

}
