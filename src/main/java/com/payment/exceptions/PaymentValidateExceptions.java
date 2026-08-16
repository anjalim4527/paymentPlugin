package com.payment.exceptions;

import java.util.List;

import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class PaymentValidateExceptions extends RuntimeException{
	
	private final List<String> errors;
	
	public PaymentValidateExceptions(List<String> erros)
	{
		this.errors  = erros;
	}
	
	public  List<String> getErrors()
	{
		return errors;
	}
}
