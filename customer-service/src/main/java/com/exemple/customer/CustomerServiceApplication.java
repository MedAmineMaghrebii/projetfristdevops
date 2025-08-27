package com.exemple.customer;


import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;

import com.exemple.customer.config.globalconfig;
import com.exemple.customer.entites.Customer;
import com.exemple.customer.repository.CustomerRepository;

@SpringBootApplication
@EnableConfigurationProperties(globalconfig.class)
public class CustomerServiceApplication {
    public static void main(String[] args) {
        SpringApplication.run(CustomerServiceApplication.class, args);
    }
    
    @Bean
    CommandLineRunner commandLineRunner(CustomerRepository customerRepository) {
    	return args ->{
Customer customer1 =Customer.builder().firstName("amine").lastName("maghrebi").email("maghrebimoahmedamine350@gmail.com").build();
Customer customer2 =Customer.builder().firstName("tahbet").lastName("houni").email("tahbethouni@gmail.com").build();

    		customerRepository.save(customer1);
    		customerRepository.save(customer2);

    		
    	};
    } 
    
    
    
    
    
    
    
    
    
}


