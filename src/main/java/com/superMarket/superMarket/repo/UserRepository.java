package com.superMarket.superMarket.repo;

import com.superMarket.superMarket.model.Users;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.CrudRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<Users, Long> {
}
