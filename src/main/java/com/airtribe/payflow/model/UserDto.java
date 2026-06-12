package com.airtribe.payflow.model;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;

public class UserDto {
	
	@NotNull
	private String name;
	
	@Pattern(
	        regexp = "^[a-zA-Z0-9._-]{2,256}@[a-zA-Z]{2,64}$",
	        message = "Invalid UPI ID format"
	    )
	private String upiId;
	
	@NotNull
	@Positive(message = "Amount must be greater than zero")
	private Double balance;
	
	@Pattern(
	        regexp = "^[6-9]\\d{9}$",
	        message = "Invalid phone number"
	    )
	private String phoneNumber;

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getUpiId() {
		return upiId;
	}

	public void setUpiId(String upiId) {
		this.upiId = upiId;
	}

	public Double getBalance() {
		return balance;
	}

	public void setBalance(Double balance) {
		this.balance = balance;
	}

	public String getPhoneNumber() {
		return phoneNumber;
	}

	public void setPhoneNumber(String phoneNumber) {
		this.phoneNumber = phoneNumber;
	}
	
	


}
