package com.example.demo.controller;

import com.example.demo.model.Role;
import com.example.demo.model.User;
import com.example.demo.repository.RoleRepository;
import com.example.demo.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.Collections;
import java.util.HashSet;
import java.util.Optional;

@RestController
public class AuthController {

    @Autowired
    private  UserRepository userRepository;

    @Autowired
    private RoleRepository roleRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;


    @PostMapping("/register")
    public String registerUser(@RequestBody User user, @RequestParam(defaultValue = "USER") String role) {
        Optional<User> userCheck = userRepository.findByUsername(user.getUsername());

        if (userCheck.isPresent()) {
            return "Username already taken!";
        }

        user.setPassword(passwordEncoder.encode(user.getPassword()));

        String roleName = "ROLE_" + role.toUpperCase();
        Role foundRole = roleRepository.findByName(roleName);
        if (foundRole == null) {
            foundRole = new Role();
            foundRole.setName(roleName);
            foundRole = roleRepository.save(foundRole);
        }

        user.setRoles(new HashSet<>(Collections.singletonList(foundRole)));

        userRepository.save(user);

        return "User '" + user.getUsername() + "' created with role '" + roleName + "'";
    }



}
