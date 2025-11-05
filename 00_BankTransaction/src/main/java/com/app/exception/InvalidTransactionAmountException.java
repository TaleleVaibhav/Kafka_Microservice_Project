package com.app.exception;

public class InvalidTransactionAmountException extends RuntimeException {
	
	public InvalidTransactionAmountException(String msg) {
		super(msg);
	}

}
