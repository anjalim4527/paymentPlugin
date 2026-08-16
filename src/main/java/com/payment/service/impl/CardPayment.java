package com.payment.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.payment.enums.PaymentStatus;
import com.payment.enums.PaymentType;
import com.payment.request.PaymentRequest;
import com.payment.response.PaymentResponse;
import com.payment.service.PaymentMethod;

@Service 
public class CardPayment implements PaymentMethod{

	@Autowired
	private Validate validate;
	
	@Override
	public PaymentResponse pay(PaymentRequest request) {
		
		validate.validate(request);
		System.out.println("Card");
		return new PaymentResponse(PaymentStatus.SUCCESS,
				"1",
				"completed");
	}

	@Override
	public PaymentType getPaymentType()
	{
		return PaymentType.CARD;
	}
}
