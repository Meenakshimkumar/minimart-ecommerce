package com.project.ecommerce.minimart.service;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import java.util.Optional;

import org.junit.jupiter.api.*;
import org.mockito.*;
import org.springframework.boot.test.context.SpringBootTest;

import com.project.ecommerce.minimart.model.*;
import com.project.ecommerce.minimart.repository.*;

@SpringBootTest
public class MinimartServiceTest {
	
	@InjectMocks
	private MinimartService service;
	
	@Mock
	private ProductRepository productRepo;
	
	@Mock
	private CustomerRepository customerRepo;
	
	@Mock
	private PurchaseRepository purchaseRepo;
	
	@Test
	void testAddProductSuccess() {
		Product product = new Product("Laptop", "Electronics", 50000, 10);
		
		when(productRepo.findByNameIgnoreCase("Laptop")).thenReturn(Optional.empty());
		
		String result = service.addProduct(product);
		
		assertEquals("Product Added Successfully!!", result);
		verify(productRepo).save(product);
	}
	
	@Test
	void testAddProductDuplicate() {
		Product product = new Product("Laptop", "Electronics", 50000, 10);
		
		when(productRepo.findByNameIgnoreCase("Laptop")).thenReturn(Optional.of(product));
		
		String result = service.addProduct(product);
		
		assertEquals("Product Already Exists!!", result);
	}
	
	@Test
	void testAddProductInvalid() {
		Product product = new Product("Laptop", "Electronics", -100, 10);
		
		String result = service.addProduct(product);
		
		assertEquals("Invalid Product!!", result);

	}
	
	@Test
	void testBuyProductSuccess() {

	    Customer customer = new Customer("Raj", "1234567890");
	    Product product = new Product("Laptop", "Electronics", 50000, 10);

	    when(customerRepo.findByNameIgnoreCase("Raj")).thenReturn(Optional.of(customer));
	    when(productRepo.findByNameIgnoreCase("Laptop")).thenReturn(Optional.of(product));

	    String result = service.buyProducts("Raj", "Laptop", 2);

	    assertEquals("Purchase Successful!!", result);
	    assertEquals(8, product.getQuantity());
	    verify(productRepo).save(product);
	    verify(purchaseRepo).save(any(Purchase.class));
	}
	
	@Test
	void testBuyProductInsufficientStock() {

	    Customer customer = new Customer("Raj", "1234567890");
	    Product product = new Product("Laptop", "Electronics", 50000, 2);

	    when(customerRepo.findByNameIgnoreCase("Raj")).thenReturn(Optional.of(customer));
	    when(productRepo.findByNameIgnoreCase("Laptop")).thenReturn(Optional.of(product));
	    
	    String result = service.buyProducts("Raj", "Laptop", 5);
		
		assertEquals("No Enough Stocks!!", result);

	}
	
	@Test
	void testBuyProductCustomerNotFound() {

	    when(customerRepo.findByNameIgnoreCase("Raj")).thenReturn(Optional.empty());

	    String result = service.buyProducts("Raj", "Laptop", 5);
		
		assertEquals("Customer Not Found!!", result);
	}
	
}
