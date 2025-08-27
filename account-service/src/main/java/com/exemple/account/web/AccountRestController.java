package com.exemple.account.web;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.annotation.RestController;

import com.exemple.account.clients.CustomerRestClient;
import com.exemple.account.entites.BankAccount;
import com.exemple.account.model.Customer;
import com.exemple.account.repository.AccountRepository;

@RestController
public class AccountRestController {

    @Autowired
    private AccountRepository AccountRepository;
    @Autowired 
    private CustomerRestClient customerRestClient ;

    @GetMapping
    public List<BankAccount> getAllAccounts() {
        return AccountRepository.findAll();
    }

    @GetMapping("/accounts/{id}")
    public Optional<BankAccount> getAccountById(@PathVariable("id") String id) {  
       Optional<BankAccount> account = AccountRepository.findById(id);
       BankAccount accou = account.get();
        Customer customer = customerRestClient.findCustomerById(accou.getCustomerId());
        account.get().setCustomer(customer);
        return  account ;
             
    }

    @PostMapping
    public BankAccount saveAccount(@RequestBody BankAccount bankAccount) {
        return AccountRepository.save(bankAccount);
    }

    @DeleteMapping("/{id}")
    public void deleteAccount(@PathVariable String id) {
        AccountRepository.deleteById(id);
    }
}