package com.payment.factory;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Component;

import com.payment.enums.PaymentType;
import com.payment.service.PaymentMethod;

@Component
public class FactoryMethod {
	
	
//	public static  PaymentMethod getPaymentMethod(PaymentType type)
//	{
//		switch(type)
//		{
//		case CARD: return new CardPayment();
//		case UPI : return new UpiPayment();
//		default : throw new IllegalArgumentException("Unsupported Paymen");
//		}
		
		private final Map<PaymentType,PaymentMethod> paymentMethods;
		
		
		public FactoryMethod(List<PaymentMethod> methods)
		{
			paymentMethods = new HashMap<>();
			
			for(PaymentMethod method : methods)
			{
				paymentMethods.put(method.getPaymentType(), method);
			}
		}
		
		public PaymentMethod getPaymentMethod(PaymentType type)
		{
			PaymentMethod method = paymentMethods.get(type);
			System.out.println("type "+method);
			if(method == null)
			{
				throw new IllegalArgumentException("Unsupported Method"+type);
			}
			
			return method;
	}
		
		
}

	

