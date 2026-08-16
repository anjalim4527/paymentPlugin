package com.payment.service.impl;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Component;

import com.payment.exceptions.PaymentValidateExceptions;
import com.payment.request.PaymentRequest;

@Component
public class Validate {
	
	public void validate(PaymentRequest request)
	{
		List<String> errors = new ArrayList<>();
		
		if(request.getAmount()<0)
		{
			errors.add("Amount should be greater than 0");
		}
		
		if(!errors.isEmpty())
		{
			throw new PaymentValidateExceptions(errors);
		}
	}

}
