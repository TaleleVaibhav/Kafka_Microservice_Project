package com.app.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.app.model.AccountReq;
import com.app.model.Transaction;
import com.app.model.TransactionDetails;
import com.app.service.TransactionService;


@RequestMapping("/transaction")
@RestController
public class TransactionController {
	
	@Autowired
	private TransactionService transactionService;

	@PostMapping("/credit")
	public Transaction credit(@RequestBody TransactionDetails details) {
		
		return transactionService.creditAmount(details);
		
		
	}
	
	@PostMapping("/debit")
	public Transaction debit(@RequestBody TransactionDetails details) {
		
		return transactionService.debitAmount(details);
			
	}
	
	
	@PostMapping("/by-accountNumber")
	public List<Transaction> getTransByAccNo(@RequestBody AccountReq request) {
		
		String accountNumber = request.getAccountNumber();
		
		return transactionService.findTransByAccountNo(accountNumber);	
	}
	
	 @PostMapping("/transactions/pdf")
	    public ResponseEntity<byte[]> getTransactionsPDF(@RequestBody AccountReq request) {
	    	
	    	String accountNumber = request.getAccountNumber();
	    	
	        List<Transaction> transactions = transactionService.findTransByAccountNo(accountNumber);
	        byte[] pdfBytes = transactionService.generateTransactionPDF(transactions);

	        HttpHeaders headers = new HttpHeaders();
	        headers.setContentType(MediaType.APPLICATION_PDF);
	        headers.setContentDispositionFormData("filename", "transactions.pdf");

	        return new ResponseEntity<>(pdfBytes, headers, HttpStatus.OK);
	    }
}
