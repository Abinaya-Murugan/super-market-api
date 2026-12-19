package com.superMarket.superMarket.repo;


import com.superMarket.superMarket.model.Order;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.CrudRepository;

public interface OrdersRepository extends JpaRepository<Order,Long> {
}
