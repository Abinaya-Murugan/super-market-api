package com.superMarket.superMarket.model;

public class DiscountFactory {

    public static DiscountType getDiscountType(DiscountTypeEnum discountTypeEnum) {
        switch (discountTypeEnum) {
            case FLAT:
                return new FlatDiscount();
            case PERCENT:
                return new PercentageDiscount();
            default:
                return new NoDiscount();
        }
    }
}
