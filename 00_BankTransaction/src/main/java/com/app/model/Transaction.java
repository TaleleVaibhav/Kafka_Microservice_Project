package com.app.model;

import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Transient;
import lombok.Data;


@Data
@Entity
public class Transaction {
	


	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int transactionId;
	
	private String accountNumber;
	
	private double amount;
	
	@Enumerated(EnumType.STRING)
	private TransactionType transactionType;
	
	private LocalDateTime date;
	
	@Transient
	private Account account;
	

}
