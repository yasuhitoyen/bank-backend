package com.yasu.bank_crud.controllers;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.yasu.bank_crud.models.Account;
import com.yasu.bank_crud.models.Transaction;
import com.yasu.bank_crud.services.TransactionService;

@RestController
public class TransactionController {
	
	private final TransactionService transactionService;
	
	public TransactionController(TransactionService transactionService) {
		this.transactionService = transactionService;
	}
	
	@GetMapping("/accounts")
	public ResponseEntity<List<Account>> getAllAccounts() {
		
		var allAccounts = transactionService.getAllAccounts();
		
		return ResponseEntity
				.status(HttpStatus.OK)
				.body(allAccounts);
	}
	
	@PostMapping("/register")
	public void registerUser(@RequestBody Account account) {
		transactionService.registerUser(account);
	}
	
	@PostMapping("/transfer")
	public void transferMoney(@RequestBody Transaction transaction) {
		
		transactionService.transferMoney(transaction.getIdSender(), transaction.getIdReceiver(), transaction.getAmount());
	}

}
