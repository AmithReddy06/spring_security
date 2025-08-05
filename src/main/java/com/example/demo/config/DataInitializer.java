package com.example.demo.config;

import java.util.Collections;
import java.util.HashSet;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

import com.example.demo.model.Role;
import com.example.demo.model.User;
import com.example.demo.repository.RoleRepository;
import com.example.demo.repository.UserRepository;

@Configuration
public class DataInitializer {


    @Bean
    CommandLineRunner init(UserRepository userRepo, RoleRepository roleRepo, PasswordEncoder passwordEncoder) {
        return args -> {
            Role adminRole = roleRepo.findByName("ROLE_ADMIN");
            if (adminRole == null) {
                adminRole = new Role();
                adminRole.setName("ROLE_ADMIN");
                adminRole = roleRepo.save(adminRole);
            }

            Role userRole = roleRepo.findByName("ROLE_USER");
            if (userRole == null) {
                userRole = new Role();
                userRole.setName("ROLE_USER");
                userRole = roleRepo.save(userRole);
            }

            if (userRepo.findByUsername("admin").isEmpty()) {
                User admin = new User();
                admin.setUsername("surya");
                admin.setPassword(passwordEncoder.encode("surya123"));
                admin.setRoles(new HashSet<>(Collections.singletonList(adminRole)));
                userRepo.save(admin);
            }

            if (userRepo.findByUsername("user").isEmpty()) {
                User user = new User();
                user.setUsername("nataraj");
                user.setPassword(passwordEncoder.encode("nataraj123"));
                user.setRoles(new HashSet<>(Collections.singletonList(userRole)));
                userRepo.save(user);
            }
        };
    }
}





