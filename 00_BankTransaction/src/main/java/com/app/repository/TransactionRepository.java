package com.app.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.app.model.Transaction;

@Repository
public interface TransactionRepository extends JpaRepository<Transaction, Integer> {
	
	@Query("SELECT t FROM Transaction t WHERE t.accountNumber = :accountNumber ORDER BY t.date DESC limit 10")
	List<Transaction> findByAccountNumber(String accountNumber);

}
