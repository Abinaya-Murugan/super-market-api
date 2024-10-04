package com.superMarket.superMarket.repo;

import com.superMarket.superMarket.domain.Users;
import org.springframework.data.repository.CrudRepository;

import java.util.Optional;

public interface UserRepository extends CrudRepository<Users, Long> {
    Optional<Users> findByUsername(String email);
    Optional<Users> findByEmail(String email);
}
