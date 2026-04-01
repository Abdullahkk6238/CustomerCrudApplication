package com.abdullah.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.abdullah.entities.Customer;
import com.abdullah.repository.CustomerRepository;

@Service
public class CustomerService {
	
	private final CustomerRepository customerRepository;

	public CustomerService(CustomerRepository customerRepository) {
		this.customerRepository = customerRepository;
	}
	
	
	public List<Customer> getAllCustomer(){
		
		return (List<Customer>) customerRepository.findAll();
	}
	
	public Optional<Customer> getCustomerById(Long id) {
		return customerRepository.findById(id);
	}
	
	public Customer save(Customer customer) {
		return customerRepository.save(customer);
	}
	
	public void deleteById(Long id) {
		customerRepository.deleteById(id);
	}

}
