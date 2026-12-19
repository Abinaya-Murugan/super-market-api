package com.superMarket.superMarket;

import com.superMarket.superMarket.model.Manager;
import com.superMarket.superMarket.model.Product;
import com.superMarket.superMarket.model.Users;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.List;

@SpringBootApplication
public class SuperMarketApplication {

	List<Product> products;

	List<Users> users;

	List<Manager> managers;

	public static void main(String[] args) {
		SpringApplication.run(SuperMarketApplication.class, args);
	}

}
