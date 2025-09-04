package com.yasu.bank_crud.models;

import java.math.BigDecimal;

public class Transaction {

	private long idSender;
	private long idReceiver;
	private BigDecimal amount;
	
	public BigDecimal getAmount() {
		return amount;
	}
	public void setAmount(BigDecimal amount) {
		this.amount = amount;
	}
	public long getIdReceiver() {
		return idReceiver;
	}
	public void setIdReceiver(long idReceiver) {
		this.idReceiver = idReceiver;
	}
	public long getIdSender() {
		return idSender;
	}
	public void setIdSender(long idSender) {
		this.idSender = idSender;
	}
}
