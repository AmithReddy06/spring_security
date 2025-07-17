// File: src/main/java/com/example/securitydemo/config/SecurityConfig.java

package com.example.demo.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;


@EnableMethodSecurity(prePostEnabled = true)
@Configuration
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
            .authorizeHttpRequests(auth -> auth
                .requestMatchers("/public").permitAll()   
                .requestMatchers("/admin").hasRole("ADMIN")
                .requestMatchers("/users").hasAnyRole("ADMIN","USER")
                .anyRequest().authenticated()
            )
            .formLogin(Customizer.withDefaults());       
        return http.build();
    }

    @Bean
    public UserDetailsService userDetailsService() {
        UserDetails user = User
            .withUsername("surya")
            .password(passwordEncoder().encode("12345"))
            .roles("USER")
            .build();


        UserDetails user2 = User 
        .withUsername("nataraj")
        .password(passwordEncoder().encode("12345"))
        .roles("USER")
        .build();


        UserDetails admin = User
        .withUsername("ranga")
        .password(passwordEncoder().encode("12345"))
        .roles("ADMIN")
        .build();

        UserDetails admin2 = User
        .withUsername("bharat")
        .password(passwordEncoder().encode("12345"))
        .roles("ADMIN")
        .build();

        return new InMemoryUserDetailsManager(user, user2, admin, admin2);
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
}
