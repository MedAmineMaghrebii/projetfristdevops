package com.exemple.account.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.exemple.account.entites.BankAccount;
public interface AccountRepository extends JpaRepository<BankAccount, String> {

}
