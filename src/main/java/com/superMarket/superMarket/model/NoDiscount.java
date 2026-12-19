package com.superMarket.superMarket.model;

public class NoDiscount implements DiscountType {

    @Override
    public double discount(Product product) {
        return product.getPrice();
    }
}
