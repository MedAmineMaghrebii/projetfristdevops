package com.exemple.account.entites;

import java.time.LocalDate;

import com.exemple.account.enums.AccountType;
import com.exemple.account.model.Customer;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import jakarta.persistence.Transient;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Builder

public class BankAccount {
	@Id
	private String accountId;
	private double balance;
	private LocalDate createAT;
	private String currency;
	@Enumerated(EnumType.STRING)
	private AccountType type ;
	@Transient
	private Customer customer ;
	private Long customerId ;

}
