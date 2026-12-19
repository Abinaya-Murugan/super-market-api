package com.superMarket.superMarket.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;


@Entity
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long productId;

    private String name;

    @Column(length = 2000)
    private String description;

    @ManyToOne(optional = false)
    @JoinColumn(name = "category_id")
    private ProductCategory productCategory;

    private double price;

    @Enumerated(EnumType.STRING)
    private DiscountTypeEnum discountType = DiscountTypeEnum.NONE;

    private double discountValue;

    public void setPrice(double newPrice) {
        this.price = newPrice;
    }

    public void setDiscount(DiscountTypeEnum type, double value) {
        this.discountType = type;
        this.discountValue = value;
    }
}