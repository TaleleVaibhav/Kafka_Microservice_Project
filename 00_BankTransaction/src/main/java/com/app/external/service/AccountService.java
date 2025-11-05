package com.app.external.service;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import com.app.model.Account;
import com.app.model.AccountReq;

@FeignClient(name= "ACCOUNT-SERVICE", url = "http://localhost:8052/account")
public interface AccountService {
	
	@PostMapping("/by-accountNumber")
	public Account getByAccountNumber(@RequestBody AccountReq request);
	
	@PostMapping("/update/{accountId}")
	public Account updateAccountDetails(@RequestBody Account updateAccount,@PathVariable Integer accountId);
		

}
