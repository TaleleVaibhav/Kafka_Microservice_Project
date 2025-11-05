package com.app.service;


import java.util.List;

import com.app.model.Transaction;
import com.app.model.TransactionDetails;

public interface TransactionService {

	Transaction creditAmount(TransactionDetails details);
	
	Transaction debitAmount(TransactionDetails details);
	
	List<Transaction> findTransByAccountNo(String accountNumber);
	
	 byte[] generateTransactionPDF(List<Transaction> transactions);
	
}
