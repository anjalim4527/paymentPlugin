package com.payment;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import com.payment.enums.PaymentType;
import com.payment.request.PaymentRequest;
import com.payment.response.PaymentResponse;
import com.payment.service.impl.PaymentService;

@SpringBootApplication
public class PaymentServiceApplication implements CommandLineRunner{

	@Autowired
	public PaymentService paymentService;
	
	
	public static void main(String[] args) {
		SpringApplication.run(PaymentServiceApplication.class, args);
		
	
	}


	@Override
    public void run(String... args) {

        PaymentRequest request =
                new PaymentRequest(
                        "TXN101",
                        112,
                        PaymentType.UPI
                );
       System.out.println("request"+request.getPaymentType());
        PaymentResponse response =
                paymentService.processPayment(request);

        System.out.println(response.getMessage());
    }
}
