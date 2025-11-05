package com.app.model;

import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Transient;
import lombok.Data;

@Data
public class Account {

private int accountId;
	
	private String accountNumber;
	
	private double balence;
	
	@Enumerated(EnumType.STRING)
	private AccountType accountType;
	
	private int userId;
	
	@Transient
	private User user;

}
