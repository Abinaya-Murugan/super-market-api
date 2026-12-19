package com.superMarket.superMarket.service;

import com.superMarket.superMarket.model.Order;
import com.superMarket.superMarket.payment.PaymentInterface;
import org.springframework.stereotype.Service;

@Service
public class PaymentService {

    private final PaymentInterface paymentInterface;

    public PaymentService(PaymentInterface paymentInterface) {
        this.paymentInterface = paymentInterface;
    }

    public boolean pay(Order order) {
        return paymentInterface.pay(order);
    }
}