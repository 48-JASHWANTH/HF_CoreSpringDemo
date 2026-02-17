package org.example.paymentService;

import org.example.PaymentService;

public class CreditCardService implements PaymentService {
    @Override
    public void makePayment(double amount) {
        System.out.println("Made payment of "+amount+" using Credit Card....");
    }
}
