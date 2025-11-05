package com.app.service;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Service;

import com.app.exception.InvalidTransactionAmountException;
import com.app.exception.LowBalenceException;
import com.app.external.service.AccountService;
import com.app.model.Account;
import com.app.model.Transaction;
import com.app.model.TransactionDetails;
import com.app.model.TransactionType;
import com.app.repository.TransactionRepository;
import com.itextpdf.text.BaseColor;
import com.itextpdf.text.Chunk;

import com.itextpdf.text.Document;
import com.itextpdf.text.DocumentException;
import com.itextpdf.text.Element;
import com.itextpdf.text.Font;
import com.itextpdf.text.FontFactory;
import com.itextpdf.text.Image;
import com.itextpdf.text.PageSize;
import com.itextpdf.text.Phrase;
import com.itextpdf.text.Rectangle;
import com.itextpdf.text.pdf.PdfPCell;
import com.itextpdf.text.pdf.PdfPTable;
import com.itextpdf.text.pdf.PdfWriter;

@Service
public class TransactionServiceImpl implements TransactionService {
	
	@Autowired
	private TransactionRepository transactionRepository;
	
	@Autowired
	private AccountService accountService;

	@Override
	public Transaction creditAmount(TransactionDetails details) {
		
		Account account = accountService.getByAccountNumber(details.getRequest());
		Transaction transaction = new Transaction();
		
		if(account != null) {
			
			double balence = account.getBalence();
			
			double newBalence = balence + details.getAmount();
			
			account.setBalence(newBalence);
			
			Account updateBal =  accountService.updateAccountDetails(account, account.getAccountId());
			
			if(updateBal != null) {
				
				transaction.setTransactionType(TransactionType.CREDIT);
				transaction.setAccountNumber(details.getRequest().getAccountNumber());
				transaction.setAmount(details.getAmount());
				transaction.setDate(LocalDateTime.now());
				
			}
			
		}
		
		return transactionRepository.save(transaction);
	}

	@Override
	public Transaction debitAmount(TransactionDetails details) {
		Account account = accountService.getByAccountNumber(details.getRequest());
		Transaction transaction = new Transaction();
		
		if(account != null) {
			
			 double balance = account.getBalence();
	         double amountToWithdraw = details.getAmount();
			
	         if (balance - amountToWithdraw < 500) {
	                throw new LowBalenceException("Account balance is too low. Avl Balance = "+ balance + " Maintain the Min Balance 500 Rs" );
	            }
	            
	          
	            if (amountToWithdraw <= 0 || amountToWithdraw > balance) {
	                throw new InvalidTransactionAmountException("Invalid transaction amount.");
	            }
	            
	            double newBalance = balance - amountToWithdraw;
	            account.setBalence(newBalance);
	            accountService.updateAccountDetails(account, account.getAccountId());
			
				
				transaction.setTransactionType(TransactionType.DEBIT);
				transaction.setAccountNumber(details.getRequest().getAccountNumber());
				transaction.setAmount(details.getAmount());
				transaction.setDate(LocalDateTime.now());
			
			
		}
		
		return transactionRepository.save(transaction);
	}

	@Override
	public List<Transaction> findTransByAccountNo(String accountNumber) {
		
		return transactionRepository.findByAccountNumber(accountNumber);
	}

	
	
	 public byte[] generateTransactionPDF(List<Transaction> transactions) {
	        Document document = new Document(PageSize.A4);
	        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();

	        try {
	            PdfWriter.getInstance(document, byteArrayOutputStream);
	            document.open();

	            // Add space at the top
	            PdfPTable spaceTable = new PdfPTable(1);
	            spaceTable.setWidthPercentage(100);
	            PdfPCell spaceCell = new PdfPCell();
	            spaceCell.setMinimumHeight(0f); // Adjust height as needed
	            spaceCell.setBorder(PdfPCell.NO_BORDER);
	            spaceTable.addCell(spaceCell);
	            document.add(spaceTable);
	            
	            // Add heading
	          /*  PdfPTable headingTable = new PdfPTable(1);
	            PdfPCell headingCell = new PdfPCell(new Phrase("Transaction Report", FontFactory.getFont(FontFactory.HELVETICA_BOLD, 16)));
	            headingCell.setBorder(PdfPCell.NO_BORDER);
	            headingCell.setHorizontalAlignment(Element.ALIGN_CENTER);
	            headingTable.addCell(headingCell);
	            document.add(headingTable); 
	            */

	            // Load SBI logo
	            ClassPathResource resource = new ClassPathResource("sbi_yonoB.png");
	            Image sbiLogo = Image.getInstance(resource.getURL());
	            sbiLogo.scaleToFit(200, 150); // Adjust size of the image

	            // Add SBI logo
	            PdfPCell logoCell = new PdfPCell(sbiLogo);
	            logoCell.setBorder(PdfPCell.NO_BORDER);
	            logoCell.setHorizontalAlignment(Element.ALIGN_LEFT);
	            logoCell.setVerticalAlignment(Element.ALIGN_TOP);
	            PdfPTable logoTable = new PdfPTable(1);
	            logoTable.addCell(logoCell);
	            document.add(logoTable);

	            // Load signature logo
	            ClassPathResource signatureResource = new ClassPathResource("sign.png");
	            Image signatureLogo = Image.getInstance(signatureResource.getURL());
	            signatureLogo.scaleToFit(100, 80); // Adjust size of the image

	            // Add signature logo
	            PdfPCell signatureCell = new PdfPCell(signatureLogo);
	            signatureCell.setBorder(PdfPCell.NO_BORDER);
	            signatureCell.setHorizontalAlignment(Element.ALIGN_RIGHT);
	            signatureCell.setVerticalAlignment(Element.ALIGN_BOTTOM);
	            PdfPTable signatureTable = new PdfPTable(1);
	            signatureTable.addCell(signatureCell);
	            document.add(signatureTable);
	            
	            // Add transaction data table
	            PdfPTable transactionTable = createTransactionTable(transactions);
	            document.add(transactionTable);

	            document.close();

	        } catch (DocumentException | IOException e) {
	            e.printStackTrace();
	        }

	        return byteArrayOutputStream.toByteArray();
	    }


	private PdfPTable createTransactionTable(List<Transaction> transactions) throws DocumentException {
	    PdfPTable table = new PdfPTable(4); // Adjust column count as per your transaction fields
	    table.setWidthPercentage(100); // Make the table fill the entire width of the page
	    float[] columnWidths = {3, 2, 2, 3}; // Adjust column widths as needed
	    table.setWidths(columnWidths);

	    Font headerFont = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 12, BaseColor.WHITE);
	    Font cellFont = FontFactory.getFont(FontFactory.HELVETICA, 10, BaseColor.BLACK);

	    // Header row with colored background and bold text
	    addTableCell(table, "Account Number", headerFont, new BaseColor(0,123,255), 10);
	    addTableCell(table, "Amount", headerFont, new BaseColor(0,123,255), 10);
	    addTableCell(table, "Type", headerFont, new BaseColor(0,123,255), 10);
	    addTableCell(table, "Date", headerFont, new BaseColor(0,123,255), 10);

	    // Add transaction data to table
	    for (Transaction transaction : transactions) {
	        // Data cells with centered content and white background
	        addTableCell(table, transaction.getAccountNumber(), cellFont, BaseColor.WHITE, 7); 
	        addTableCell(table, String.valueOf(transaction.getAmount()), cellFont, BaseColor.WHITE, 7);
	        addTableCell(table, transaction.getTransactionType().toString(), cellFont, BaseColor.WHITE, 7); 
	        addTableCell(table, transaction.getDate().toString(), cellFont, BaseColor.WHITE, 7); 
	    }

	    return table;
	}

	private void addTableCell(PdfPTable table, String text, Font font, BaseColor backgroundColor, int padding) {
	    PdfPCell cell = new PdfPCell(new Phrase(text, font));
	    cell.setHorizontalAlignment(Element.ALIGN_CENTER);
	    cell.setBackgroundColor(backgroundColor);
	    cell.setPadding(padding);
	    table.addCell(cell);
	}


	
}
	        
