package com.superMarket.superMarket.service;

import com.superMarket.superMarket.model.Users;
import com.superMarket.superMarket.repo.UserRepository;

public class UserService {

    UserRepository userRepository;

    UserService (UserRepository userRepository){
        this.userRepository = userRepository;
    }

    Iterable<Users> getAllUsers(){
        return userRepository.findAll();
    }

    Iterable<Users> getUserById(Long userId){
        return userRepository.findAll().stream().filter(user -> user.getId().equals(userId)).toList();
    }

    Iterable<Users> getUserByPhoneNumber(String phoneNumber){
        return userRepository.findAll().stream().filter(user -> user.getPhoneNumber().equals(phoneNumber)).toList();
    }

    Users createUser(Users user){
        if(user.getName() == null || user.getPhoneNumber() == null){
            throw new IllegalArgumentException("Name and Phone Number cannot be null");
        }
        if(getUserByPhoneNumber(user.getPhoneNumber()).iterator().hasNext()){
            throw new IllegalArgumentException("User with this phone number already exists");
        }
        if(user.getPhoneNumber().length() != 10){
            throw new IllegalArgumentException("Phone Number must be 10 digits");
        }

        return userRepository.save(user);
    }
}
