package com.booklending.library.management.service;

import com.booklending.library.management.entity.UserEntity;
import com.booklending.library.management.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class CustomUserDetailsService implements UserDetailsService {

    @Autowired
    private UserRepository userRepository;
    @Override
    public UserDetails loadUserByUsername(String username) {
        return User.withUsername("testuser")
                .password(new BCryptPasswordEncoder().encode("testpass"))
                .roles("ROLE_USER")
                .build();
    }
//    @Override
//    public UserDetails loadUserByUsername(String username) {
//        UserEntity userEntity = userRepository.findByUsername(username)
//                .orElseThrow(() -> new UsernameNotFoundException("User not found"));
//
//        return User.withUsername(userEntity.getUsername())
//                .password(userEntity.getPassword())
//                .roles(userEntity.getRoles().split(","))
//                .build();
//    }

}


