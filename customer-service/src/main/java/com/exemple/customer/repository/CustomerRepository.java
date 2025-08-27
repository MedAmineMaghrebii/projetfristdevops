package com.exemple.customer.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.exemple.customer.entites.Customer;

public interface CustomerRepository extends JpaRepository<Customer, Long>{

}
