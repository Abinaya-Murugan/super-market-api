package com.superMarket.superMarket.service;

import com.stripe.param.checkout.SessionCreateParams;
import com.superMarket.superMarket.model.Order;
import com.superMarket.superMarket.model.OrderStatus;
import com.superMarket.superMarket.repo.OrdersRepository;
import org.springframework.stereotype.Service;

import java.security.PublicKey;
import java.util.List;


@Service
public class OrderService {

    OrdersRepository ordersRepository;
    PaymentService paymentService;

    OrderService (OrdersRepository ordersRepository, PaymentService paymentService){
        this.ordersRepository = ordersRepository;
        this.paymentService = paymentService;
    }

    public List<Order> getAllOrders(){
        return ordersRepository.findAll();
    }

    public List<Order> getOrdersByUserId(Long userId){
        return ordersRepository.findAll().stream().filter(order -> order.getUser().getId().equals(userId)).toList();
    }

    public Order getOrderByOrderId(Long orderId){
        return ordersRepository.findAll().stream().filter(order -> order.getId().equals(orderId)).findFirst().orElse(null);
    }


    public Order createOrder(Order order){
        if(order.getUser() == null || order.getOrderItems() == null || order.getOrderItems().isEmpty()){
            throw new IllegalArgumentException("User and Order Items cannot be null or empty");
        }
        if(getOrderByOrderId(order.getId()) != null){
            throw new IllegalArgumentException("Order with this ID already exists");
        }
        ordersRepository.save(order);
        if(paymentService.pay(order)){
            order.setOrderStatus(OrderStatus.PAID);
        } else {
            order.setOrderStatus(OrderStatus.UNPAID);
        }

        return order;
    }

}
