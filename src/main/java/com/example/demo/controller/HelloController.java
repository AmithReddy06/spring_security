package com.example.demo.controller;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;



@RestController
public class HelloController {
    

    // learning roles and authorization
    @GetMapping("/hello")
    public String securedHello(Authentication auth) {
        return "Hello, secured world! You are: " + auth.getName()+". You are permitted for"+auth.getAuthorities()	+" are you authenticated?"+auth.isAuthenticated();

    }

    @GetMapping("/admin")
    public String adminPage(Authentication auth){
        return "welcome admin";
    }

    @GetMapping("/users")
    public String userPage(Authentication auth){
        return "welcome user";
    }

    @GetMapping("/public")
    public String publicHello() {
        return "Hello, public world!";
    }

    @GetMapping("/")
    public String getMethodName() {
        return "main page";
    }

    @GetMapping("/error")
    public String errorMessage() {
        return "error occurred";
    }
    
    //preauthorize usage 
    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/pre")
    public String forpreAuthorize(){
        return "worked because preauthorise expression was true";
    }
    
    @PreAuthorize("#username == authentication.name") // works if logged in user is same as #username value
    @GetMapping("/{username}")
    public String getMethodName(@PathVariable String username) {
        return "user matched with" + username;
    }
    
}
