package com.project.ecommerce.minimart.controller;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.web.servlet.MockMvc;

import com.project.ecommerce.minimart.model.Customer;
import com.project.ecommerce.minimart.model.Product;
import com.project.ecommerce.minimart.service.MinimartService;

@WebMvcTest(MinimartController.class)
public class MinimartControllerTest {

	@Autowired
	private MockMvc mockMvc;

	@MockBean
	private MinimartService service;

	@Test
	void testAddProduct() throws Exception {

		String json = """
				    {
				        "name": "Laptop",
				        "category": "Electronics",
				        "price": 50000,
				        "quantity": 10
				    }
				""";

		when(service.addProduct(any(Product.class))).thenReturn("Product Added Successfully!!");

		mockMvc.perform(post("/product").contentType("application/json").content(json)).andExpect(status().isOk())
				.andExpect(content().string("Product Added Successfully!!"));
	}

	@Test
	void testAddCustomer() throws Exception {

		String json = """
				    {
				        "name": "Raj",
				        "phoneNumber": "1234567890"
				    }
				""";

		when(service.addCustomer(any(Customer.class))).thenReturn("Customer Added Successfully!!");

		mockMvc.perform(post("/customer").contentType("application/json").content(json)).andExpect(status().isOk())
				.andExpect(content().string("Customer Added Successfully!!"));
	}
	
	@Test
	void testBuyProduct() throws Exception {

	    when(service.buyProducts("Raj", "Laptop", 2))
	            .thenReturn("Purchase Successful!!");

	    mockMvc.perform(post("/buy")
	            .param("customerName", "Raj")
	            .param("productName", "Laptop")
	            .param("quantity", "2"))
	            .andExpect(status().isOk())
	            .andExpect(content().string("Purchase Successful!!"));
	}

	@Test
	void testGetProducts() throws Exception {

	    List<Product> products = List.of(
	            new Product("Laptop", "Electronics", 50000, 10)
	    );

	    when(service.listAllProducts()).thenReturn(products);

	    mockMvc.perform(get("/product-list"))
	            .andExpect(status().isOk())
	            .andExpect(jsonPath("$[0].name").value("Laptop"));
	}
	
	@Test
	void testGetCustomers() throws Exception {

	    List<Customer> customers = List.of(
	            new Customer("Raj", "1234567890")
	    );

	    when(service.listAllCustomers()).thenReturn(customers);

	    mockMvc.perform(get("/customer-list"))
	            .andExpect(status().isOk())
	            .andExpect(jsonPath("$[0].name").value("Raj"));
	}

	@Test
	void testFilterProductByCategory() throws Exception {

	    List<Product> products = List.of(
	            new Product("Laptop", "Electronics", 50000, 10)
	    );

	    when(service.listProductByCategory("Elec")).thenReturn(products);

	    mockMvc.perform(get("/product/category")
	            .param("category", "Elec"))
	            .andExpect(status().isOk())
	            .andExpect(jsonPath("$[0].name").value("Laptop"));
	}
	
	
}
