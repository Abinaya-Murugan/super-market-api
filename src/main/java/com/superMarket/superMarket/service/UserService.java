package com.superMarket.superMarket.service;

import com.superMarket.superMarket.domain.Users;
import com.superMarket.superMarket.repo.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class UserService implements UserDetailsService {

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        Users users= userRepository.findByUsername(username).orElseThrow(() -> new UsernameNotFoundException(username));
        Collection<SimpleGrantedAuthority> authorities = getRole(users).stream()
                .map(role -> new SimpleGrantedAuthority(""+role))
                .collect(Collectors.toList());
        System.out.println(".."+users.getUserName());
        return new User(users.getUserName(), users.getPassword(), authorities);
    }

    @Autowired
    private UserRepository userRepository;

    UserService(UserRepository userRepository)
    {
        this.userRepository = userRepository;
    }

    Collection<String> getRole(Users users)
    {
        ArrayList<String> roles = new ArrayList<>();
        if(users.getRole()=="null")
            return roles;
        for(String role: users.getRole().split(","))
            roles.add(role);
        return roles;
    }

}
