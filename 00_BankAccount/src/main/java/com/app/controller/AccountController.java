package com.app.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.app.model.Account;
import com.app.model.AccountReq;
import com.app.model.RequestCheck;
import com.app.service.AccountService;

@RequestMapping("/account")
@RestController
public class AccountController {
	
	@Autowired
	private AccountService accountService;
	
	@GetMapping("/all-accounts")
	public List<Account> findAllAccounts(){
		return accountService.getAllAccounts();
	}
	
	@GetMapping("/by-userId/{userId}")
	public Account findByUserId(@PathVariable int userId){
		return accountService.getByUserId(userId);
	}
	
	@PostMapping("/create-account")
	public Account createAccount(@RequestBody RequestCheck request) {
		
		return accountService.createAccount(request); 
	}
	
	@PostMapping("/by-accountNumber")
	public Account getByAccountNumber(@RequestBody AccountReq request) {
		
		String accountNumber = request.getAccountNumber();
		
		return accountService.FindAccByAccountNumber(accountNumber);
	}

	@PostMapping("/update/{accountId}")
	public Account updateAccountDetails(@RequestBody Account updateAccount,@PathVariable Integer accountId) {
		
		return accountService.updateAccount(updateAccount, accountId);
		
	}
}
