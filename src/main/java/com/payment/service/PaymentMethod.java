package com.payment.service;

import com.payment.enums.PaymentType;
import com.payment.request.PaymentRequest;
import com.payment.response.PaymentResponse;

public interface PaymentMethod {
	
	PaymentResponse pay(PaymentRequest request);

	PaymentType getPaymentType();

}
