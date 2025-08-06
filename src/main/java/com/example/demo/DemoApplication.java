package com.example.demo;

import com.example.demo.config.JwtUtil;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.boot.SpringBootVersion;


@EnableJpaRepositories("com.example.demo.repository")
@EntityScan("com.example.demo.model")
@ComponentScan("com.example.demo")
@SpringBootApplication
public class DemoApplication {

	public static void main(String[] args) {
		JwtUtil jwtUtil = new JwtUtil();
		String token = jwtUtil.generateToken("surya@example.com");
		System.out.println("Generated Token: " + token);
		System.out.println("Extracted Username: " + jwtUtil.extractUsername(token));
		System.out.println("Is Valid: " + jwtUtil.validateToken(token, "surya@example.com"));
		System.out.println("Extracted times:"+ jwtUtil.extractExpiration(token));
		System.out.println("using version:"+SpringBootVersion.getVersion());
		SpringApplication.run(DemoApplication.class, args);
	}
}
