package org.example.paymentService;

import org.example.PaymentService;

public class DebitCardService implements PaymentService {
    @Override
    public void makePayment(double amount) {
        System.out.println("Made payment of "+amount+" using Debit Card....");
    }
}
