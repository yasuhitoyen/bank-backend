package com.yasu.bank_crud.services;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.yasu.bank_crud.models.Account;
import com.yasu.bank_crud.repositories.TransactionRepository;

@Service
public class TransactionService {
	
	private final TransactionRepository transactionRepository;
	
	public TransactionService(TransactionRepository transactionRepository) {
		this.transactionRepository = transactionRepository;
	}
	
	public List<Account> getAllAccounts() {
		return transactionRepository.findAllAccounts();
	}
	
	public void registerUser(Account account) {
		transactionRepository.save(account);
	}
	
	@Transactional
	public void transferMoney(long idSender, long idReceiver, BigDecimal amount) {
		List<Account> senderAccount = transactionRepository.findAccountById(idSender);
		List<Account> receiverAccount = transactionRepository.findAccountById(idReceiver);
		BigDecimal updatedSenderAmount = senderAccount.get(0).getAmount().subtract(amount);
		BigDecimal updatedReceiverAmount = receiverAccount.get(0).getAmount().add(amount);
		transactionRepository.setAmount(idSender, updatedSenderAmount);
		transactionRepository.setAmount(idReceiver, updatedReceiverAmount);
	}
}
