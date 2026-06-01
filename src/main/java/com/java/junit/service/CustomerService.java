package com.java.junit.service;

import com.java.junit.exception.CustomerExistsException;
import com.java.junit.exception.CustomerNotFoundException;
import com.java.junit.model.Customer;

import java.util.List;

public class CustomerService {
    private List<Customer> customers;

    public CustomerService(List<Customer> customers) {
        this.customers = customers;
    }

    public Customer save(Customer customer) {
        customers.stream().filter(c -> c.getId() == customer.getId()).findFirst().ifPresent(c -> {
            throw new CustomerExistsException("Customer already exists with id " + customer.getId());
        });
        customers.add(customer);
        return customer;

    }
    public List<Customer> findAll(){
        return customers;
    }
    public Customer findById(int id){
        return customers.stream().filter(p ->p.getId() == id).findFirst().orElseThrow(() ->new CustomerNotFoundException("Customer not found with id "+id));

    }
    public boolean deleteCustomer(int id){
        if(!customers.removeIf(p -> p.getId() == id))
        {
            throw new CustomerNotFoundException("customer with "+id+" not found");
        }
        return true;
    }
    public double getTotalBalance(){
        return customers.stream().mapToDouble(Customer :: getBalance).sum();
    }

}

