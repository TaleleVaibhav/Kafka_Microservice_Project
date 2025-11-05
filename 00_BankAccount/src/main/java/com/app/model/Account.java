package com.app.model;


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
public class Account {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int accountId;
	
	private String accountNumber;
	
	private double balence;
	
	@Enumerated(EnumType.STRING)
	private AccountType accountType;
	
	private int userId;
	
	@Transient
	private User user;
	
	

}
