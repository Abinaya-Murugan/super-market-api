package com.superMarket.superMarket.model;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;


@Component
public class FlatDiscount implements  DiscountType{

    @Value("${supermarket.discount.flat}")
    double flatDiscount;


    @Override
    public double discount(Product product) {
        double newPrice = product.getPrice() - flatDiscount;
        product.setPrice(newPrice);
        return newPrice;
    }
}
