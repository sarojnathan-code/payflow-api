package com.airtribe.payflow.model;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;

public class TransactionDto {
	
	@NotNull
	@Pattern(
	        regexp = "^[a-zA-Z0-9._-]{2,256}@[a-zA-Z]{2,64}$",
	        message = "Invalid UPI ID format"
	    )
	private String senderUpiId;
	
	@NotNull
	@Pattern(
	        regexp = "^[a-zA-Z0-9._-]{2,256}@[a-zA-Z]{2,64}$",
	        message = "Invalid UPI ID format"
	    )
	private String receiverUpiId;
	
	@NotNull
	@Positive(message = "Amount must be greater than zero")
	private Double amount;
	
	private String note;

	public String getSenderUpiId() {
		return senderUpiId;
	}

	public void setSenderUpiId(String senderUpiId) {
		this.senderUpiId = senderUpiId;
	}

	public String getReceiverUpiId() {
		return receiverUpiId;
	}

	public void setReceiverUpiId(String receiverUpiId) {
		this.receiverUpiId = receiverUpiId;
	}

	public Double getAmount() {
		return amount;
	}

	public void setAmount(Double amount) {
		this.amount = amount;
	}

	public String getNote() {
		return note;
	}

	public void setNote(String note) {
		this.note = note;
	}
	
	

}
