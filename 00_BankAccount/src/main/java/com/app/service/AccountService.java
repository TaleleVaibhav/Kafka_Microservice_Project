package com.app.service;

import java.util.List;

import com.app.model.Account;
import com.app.model.RequestCheck;
import com.app.model.User;

public interface AccountService {

	
	List<Account> getAllAccounts();
	
	Account getByUserId(int userId);
	
	Account createAccount(RequestCheck request);
	
	Account FindAccByAccountNumber(String accountNumber);
	
	Account updateAccount(Account account, Integer accountId );
	
}
