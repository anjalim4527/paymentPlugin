package com.payment.request;

import com.payment.enums.PaymentType;


public class PaymentRequest {

	
	String transId;
	double amount;
	PaymentType paymentType;
	
	public PaymentRequest(String transId, double amount, PaymentType paymentType)
	{
		this.transId = transId;
		this.amount = amount;
		this.paymentType = paymentType;
	}

	public String getTransId() {
		return transId;
	}

	public void setTransId(String transId) {
		this.transId = transId;
	}

	public double getAmount() {
		return amount;
	}

	public void setAmount(double amount) {
		this.amount = amount;
	}

	public PaymentType getPaymentType() {
		return paymentType;
	}

	public void setPaymentType(PaymentType paymentType) {
		this.paymentType = paymentType;
	}
}
