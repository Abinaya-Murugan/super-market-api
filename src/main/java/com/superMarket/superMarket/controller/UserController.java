package com.superMarket.superMarket.controller;

import com.superMarket.superMarket.domain.Users;
import com.superMarket.superMarket.repo.UserRepository;
import com.superMarket.superMarket.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@CrossOrigin(origins = {"http://localhost:3000","http://192.168.1.7:3000"})
public class UserController {

    @Autowired
    private UserRepository userRepository;
    private PasswordEncoder passwordEncoder ;

    UserController(UserRepository userRepository) {
        this.userRepository = userRepository;
        passwordEncoder = new BCryptPasswordEncoder();
    }

    @PostMapping("/register")
    public ResponseEntity<Users> register(@RequestBody Users user) {
        if(user.getUserName()==null || user.getPassword()==null || user.getPassword().length()<4 || user.getUserName().length()<2) {
            System.out.println("Username or password is empty");
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
        if (userRepository.findByUsername(user.getUserName()).isPresent()) {
            return new ResponseEntity<>(HttpStatus.CONFLICT);
        }

        if (userRepository.findByEmail(user.getEmail()).isPresent()) {
            return new ResponseEntity<>(HttpStatus.CONFLICT);
        }

        user.setPassword(passwordEncoder.encode(user.getPassword()));
        return new ResponseEntity<>(userRepository.save(user), HttpStatus.CREATED);
    }



    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody Users loginRequest) {
        System.out.println("Login request: " + loginRequest.getUserName()+"  "+loginRequest.getPassword());
        boolean isAuthenticated = authenticate(loginRequest);
        System.out.println("isAuthenticated"+isAuthenticated);
        if (isAuthenticated) {
            return ResponseEntity.ok(userRepository.findByEmail(loginRequest.getEmail()));
        } else {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Invalid credentials");
        }
    }

    public boolean authenticate(Users loginRequest) {
        Optional<Users> userOptional = userRepository.findByEmail(loginRequest.getEmail());
        System.out.println(userOptional.isPresent());
        if (userOptional.isPresent()) {
            Users user = userOptional.get();
            return passwordEncoder.matches(loginRequest.getPassword(), user.getPassword());
        }

        return false;
    }
}
