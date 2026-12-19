package com.superMarket.superMarket.payment;

import com.superMarket.superMarket.model.Order;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

@Component
public class MockPaymentInterface implements PaymentInterface {
    @Override
    public boolean pay(Order order) {
        calculateTotal(order);
        return true;
    }

    double calculateTotal(Order order){
        double total = 0;
        for (var item : order.getOrderItems()){
            total += item.getProduct().getPrice() * item.getQuantity();
        }
        return total;
    }
}
