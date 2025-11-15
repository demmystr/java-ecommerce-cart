package com.example.cartapp.config;

import com.example.cartapp.service.Cart;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Scope;

@Configuration
public class AppConfig {

    @Bean
    @Scope("prototype")  // ← кожен раз новий Cart
    public Cart cart() {
        return new Cart();
    }
}
