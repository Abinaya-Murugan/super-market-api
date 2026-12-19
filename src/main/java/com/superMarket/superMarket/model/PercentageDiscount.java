package com.superMarket.superMarket.model;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;


@Component
public class PercentageDiscount implements DiscountType{

    @Value("${supermarket.discount.percentage}")
    double discountPercent;

    @Override
    public double discount(Product product) {
        double newPrice =  (product.getPrice() * (1 - discountPercent / 100));
        product.setPrice(newPrice);
        return newPrice;
    }
}
