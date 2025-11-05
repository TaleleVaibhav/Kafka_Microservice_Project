package com.app.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.app.constants.Constants;
import com.app.exception.AccountAlreadyExistsException;
import com.app.exception.AccountNotFound;
import com.app.exception.UserNotFoundException;
import com.app.external.service.UserService;
import com.app.model.Account;
import com.app.model.AccountType;
import com.app.model.RequestCheck;
import com.app.model.User;
import com.app.repository.AccountRepository;

import io.github.resilience4j.ratelimiter.annotation.RateLimiter;

@Service
public class AccountServiceImpl implements AccountService {

	@Autowired
	private AccountRepository accountRepository;

	@Autowired
	private UserService userService;

	@Override
	public List<Account> getAllAccounts() {

		return accountRepository.findAll();
	}

	@Override
	@RateLimiter(name = "userServiceRateLimiter")
	public Account getByUserId(int userId) {

		User user = userService.findUserByUserId(userId);
		
		List<Account> account = new ArrayList<>();
		account = accountRepository.findByUserId(userId);
		
		Account acc = new Account();
		if(!account.isEmpty()) {
			acc = account.get(0);
			acc.setUser(user);
		}
		return acc;
	}

	@Override
	public Account createAccount(RequestCheck request) {

		Account account = new Account();

		// feign Client
		User user = userService.getByPanAndAddhar(request);

		if (user != null) {

			Account userAccounts = getByUserId(user.getUserId());

			if (userAccounts.getAccountNumber() != null ) {
				throw new AccountAlreadyExistsException("An account already exists for the user");
			}

			account.setAccountNumber(generateAccountNumber());
			account.setAccountType(AccountType.SAVING);
			account.setBalence(1000.00);
			account.setUserId(user.getUserId());
			account.setUser(user);

		} else {

			throw new UserNotFoundException("User not found for the given PAN and Aadhar");

		}

		return accountRepository.save(account);
	}
	
	
	@Override
	public Account updateAccount(Account account, Integer accountId) {
		
		Account existingAccount = accountRepository.findById(accountId).orElseThrow(() -> new AccountNotFound("Account Not Found"));
		
		if(existingAccount != null) {
			existingAccount.setBalence(account.getBalence());
			
		}
		
		
		return accountRepository.save(existingAccount);
	}
	
	@Override
	public Account FindAccByAccountNumber(String accountNumber) {
		
		return accountRepository.findByAccountNumber(accountNumber);
	}

	public static String generateRandomFourDigits() {
		Random random = new Random();
		int randomFourDigits = random.nextInt(10000); // Random number between 0 and 9999
		return String.format("%04d", randomFourDigits); // Format with leading zeros if necessary
	}

	private String generateAccountNumber() {
		String randomFourDigits = generateRandomFourDigits();
		return Constants.ACCOUNT_NUMBER + randomFourDigits;
	}



	

}
