package com.app.model;

import lombok.Data;

@Data
public class TransactionDetails {
	
	private AccountReq request;
	
	private double amount;

}
