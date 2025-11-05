package com.app.exception;

public class AccountAlreadyExistsException extends RuntimeException {
	
	public AccountAlreadyExistsException(String msg) {
		super(msg);
	}

}
