package com.airtribe.payflow.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.airtribe.payflow.entity.Transaction;
import com.airtribe.payflow.model.TransactionDto;
import com.airtribe.payflow.service.TransactionService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/transactions")
public class TransactionController {
	
	//Spring boot will create and maintain the lifecycle of the bean, it will create singleton bean on application startup
	@Autowired
	private TransactionService transactionService;
	
	@PostMapping
	public Transaction createTransaction(@RequestBody @Valid TransactionDto transactionDto) {
		Transaction transaction = new Transaction();
		transaction.setSenderUpiId(transactionDto.getSenderUpiId());
		transaction.setReceiverUpiId(transactionDto.getReceiverUpiId());
		transaction.setAmount(transactionDto.getAmount());
		transaction.setNote(transactionDto.getNote());
		return transactionService.sendMoney(transaction);

	}

}
