package com.exemple.customer.web;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import com.exemple.customer.entites.Customer;
import com.exemple.customer.repository.CustomerRepository;

@RestController
public class CustomerRestController {
@Autowired
	private CustomerRepository customerRepository ;
@GetMapping("/customers")
public  List<Customer> customerList(){
	return customerRepository.findAll();
	
	
}
@GetMapping("/customers/{id}")
public ResponseEntity<Customer> customerById(@PathVariable("id") Long id){
    return customerRepository.findById(id)
        .map(customer -> ResponseEntity.ok(customer))
        .orElse(ResponseEntity.notFound().build());
}




}
