package com.example.demo.controller;

import com.example.demo.config.JwtUtil;
import com.example.demo.dto.LoginRequest;
import com.example.demo.model.Role;
import com.example.demo.model.User;
import com.example.demo.repository.RoleRepository;
import com.example.demo.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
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

    @Autowired
    AuthenticationManager authenticationManager;

    @Autowired
    JwtUtil jwtUtil;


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


    @PostMapping("/login")
    public ResponseEntity<?> loginUser(@RequestBody LoginRequest loginRequest) {
        try {
            Authentication authentication = authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(
                            loginRequest.getUsername(),
                            loginRequest.getPassword()
                    )
            );
            System.out.println("This is our authentication object:"+authentication);
            // Passes credentials to Spring Security's AuthenticationManager which uses our CustomUserDetailsService to get user logged in and returns an auth object


            SecurityContextHolder.getContext().setAuthentication(authentication);
            // Stores the Authentication object into Spring Security’s context
            String jwt = jwtUtil.generateToken(loginRequest.getUsername());

            return ResponseEntity.ok(Collections.singletonMap("token", jwt));

        } catch (BadCredentialsException e) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Invalid credentials");
        }
    }




}
