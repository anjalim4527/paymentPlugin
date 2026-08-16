package com.payment.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.payment.factory.FactoryMethod;
import com.payment.request.PaymentRequest;
import com.payment.response.PaymentResponse;
import com.payment.service.PaymentMethod;

@Service
public class PaymentService {
	
	@Autowired
	private FactoryMethod factoryMethod;
	
	@Autowired
	private Validate validate;
	
	public PaymentResponse processPayment(PaymentRequest request)
	{
		
		
		PaymentMethod paymentMethod = factoryMethod.getPaymentMethod(request.getPaymentType());
		PaymentResponse response  = paymentMethod.pay(request);
		
		return response;
		
	}

}
