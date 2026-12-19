package com.superMarket.superMarket.payment;

import com.superMarket.superMarket.model.Order;

public interface PaymentInterface {
    boolean pay(Order order);
}
