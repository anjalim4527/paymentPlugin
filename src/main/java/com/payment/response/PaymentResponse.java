package com.payment.response;

import com.payment.enums.PaymentStatus;

public class PaymentResponse {

	PaymentStatus status;
	String transactionId;
	String message;
	
	
	public PaymentResponse(PaymentStatus status, String transactionId, String message)
	{
		this.status = status;
		this.transactionId = transactionId;
		this.message = message;
	}


	public PaymentStatus getStatus() {
		return status;
	}


	public void setStatus(PaymentStatus status) {
		this.status = status;
	}


	public String getTransactionId() {
		return transactionId;
	}


	public void setTransactionId(String transactionId) {
		this.transactionId = transactionId;
	}


	public String getMessage() {
		return message;
	}


	public void setMessage(String message) {
		this.message = message;
	}
}
