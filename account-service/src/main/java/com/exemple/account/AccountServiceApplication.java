package com.exemple.account;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.Bean;

import com.exemple.account.entites.BankAccount;
import com.exemple.account.enums.AccountType;
import com.exemple.account.repository.AccountRepository;

import java.time.LocalDate;
import java.util.UUID;

@SpringBootApplication
@EnableFeignClients
public class AccountServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(AccountServiceApplication.class, args);
    }

    @Bean
    CommandLineRunner commandLineRunner(AccountRepository accountRepository) {
        return args -> {
            BankAccount account1 = BankAccount.builder()
                    .accountId(UUID.randomUUID().toString())
                    .balance(1000.0)
                    .createAT(LocalDate.now())
                    .currency("EUR")
                    .type(AccountType.CURRENT_ACCOUNT)
                    .customerId(1L)
                    .build();

            BankAccount account2 = BankAccount.builder()
                    .accountId(UUID.randomUUID().toString())
                    .balance(2000.0)
                    .createAT(LocalDate.now())
                    .currency("USD")
                    .type(AccountType.SAVING_ACCOUNT)
                    .customerId(2L)
                    .build();

            accountRepository.save(account1);
            accountRepository.save(account2);
        };
    }
}
