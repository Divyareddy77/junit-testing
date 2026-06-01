package com.java.junit;

import com.java.junit.exception.CustomerExistsException;
import com.java.junit.exception.CustomerNotFoundException;
import com.java.junit.model.Customer;
import com.java.junit.service.CustomerService;
import org.junit.jupiter.api.*;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class CustomerServiceTest {
    private CustomerService customerService;
    private List<Customer> customers;

    @BeforeEach
    public void setUp(){
        customers = new ArrayList<>(List.of(
                Customer.builder()
                        .id(1)
                        .name("customer1")
                        .email("customer1@gmail.com")
                        .balance(300)
                        .build(),
                Customer.builder()
                        .id(2)
                        .name("customer2")
                        .email("customer2@gmail.com")
                        .balance(500)
                        .build()
        ));
        customerService = new CustomerService(customers);

    }
    @Test
    @DisplayName("Should add customer when valid data is provided ")
    void shouldAddCustomerWhenValidDataIsProvided(){
        Customer customer = new Customer(3,"customer3","customer3@gmail.com",200);
        Customer result = customerService.save(customer);
        assertEquals("customer3",result.getName(),"Customer name shoild be customer3");
        assertEquals(3,customerService.findAll().size(),"Customer list should have 3 customers");

    }@Test
    @DisplayName("Should throw exception when adding existing customer")
    void shouldThrowExceptionWhenAddingExistingCustomer(){
        Customer customer = new Customer(2,"customer2","customer2@gmail.com",500);
        assertThrows(CustomerExistsException.class,() ->customerService.save(customer),"customer with duplicate id should not be saved");
        assertEquals(2,customerService.findAll().size(),"Customer list should have 2 customers");
    }
    @Test
    @DisplayName("Should return customer when valid id is provided")
    void shouldReturnCustomerWhenValidIdIsProvided(){
        Customer customer = customerService.findById(1);
        assertNotNull(customer,"customer should not be null");
        assertEquals(1,customer.getId(),"Id should be 1");
        assertEquals("customer1",customer.getName(),"Name should be customer1");
    }
    @Test
    @DisplayName("should throw exception when id is not found")
    void shouldThrowExceptionWhenIdIsNotFound(){
        assertThrows(CustomerNotFoundException.class,() ->customerService.findById(3),"Customer not found with id 3");

    }
    @Test
    @DisplayName("should delete customer when valid id is provided")
    void shouldDeleteCustomerWhenValidIdIsProvided(){
        boolean result = customerService.deleteCustomer(2);
        assertTrue(result);
        assertEquals(1,customerService.findAll().size(),"customers list should contain 1 customer");
        assertThrows(CustomerNotFoundException.class, () -> customerService.findById(2),"customer not found with id 2");
    }
    @Test
    @DisplayName("should throw exception when deleting non existing customer")
    void shouldThrowExceptionWhenDeletingNonExistingCustomer(){
        assertThrows(CustomerNotFoundException.class, () ->customerService.deleteCustomer(3),"Customer not found with id 3");

    }
    @Test
    @DisplayName("should return all customers")
    void shouldReturnAllCustomers(){
        assertEquals(2,customerService.findAll().size(),"customer list should contain 2 customers");
        assertEquals(1,customerService.findById(1).getId(),"id should be 1");
        assertEquals("customer1",customerService.findById(1).getName(),"customer name should be customer1");
        assertEquals(2,customerService.findById(2).getId(),"id should be 2");
        assertEquals("customer2",customerService.findById(2).getName(),"customer name should be customer2");

    }
    @Test
    @DisplayName("should return balance of all customers")
    void shouldReturnBalanceOfAllCustomers(){
        double balance = customerService.getTotalBalance();
        assertEquals(800,customerService.getTotalBalance(),"balance should be 800");
    }

    @AfterEach
    public void tearDown(){
        customerService = null;
        customers = null;
    }


}
