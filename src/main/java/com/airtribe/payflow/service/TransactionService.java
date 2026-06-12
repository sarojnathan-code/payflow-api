package com.airtribe.payflow.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.airtribe.payflow.entity.Transaction;
import com.airtribe.payflow.repository.TransactionRepository;

@Service
public class TransactionService {
	
	
	@Autowired
	private TransactionRepository transactionRepository;
	
	public Transaction sendMoney(Transaction transaction) {
		return transactionRepository.save(transaction);
	}

}
