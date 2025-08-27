package com.exemple.account.clients;

import java.util.List;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.exemple.account.model.Customer;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;





@FeignClient(name = "CUSTOMER-SERVICE")
public interface CustomerRestClient {
    @GetMapping("/customers/{id}")
    @CircuitBreaker(name="customer-seri",fallbackMethod = "getDeflautcustomer")// un nom normal 
    Customer findCustomerById(@PathVariable("id") Long id);  // <== important @PathVariable
    @GetMapping("/customers")
    @CircuitBreaker(name="customer-ser",fallbackMethod = "getallcustomer")// un nom normal 
    List<Customer> allCustomer();
    default Customer getDeflautcustomer(Long id ,Exception exception) {
    	Customer customer = new Customer();
    	customer.setId(id);
    	customer.setFirstName("not availble");
    	customer.setLastName("not availble");
    	customer.setEmail("not availble");
    	return customer ;

    } 
    default List<Customer> getallcustomer(Exception exception){
    	return List.of();
    }
}
