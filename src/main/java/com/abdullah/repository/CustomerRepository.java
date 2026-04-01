package com.abdullah.repository;

import org.springframework.data.repository.CrudRepository;

import com.abdullah.entities.Customer;

public interface CustomerRepository extends CrudRepository<Customer, Long>{

}
