package com.ecommerce.api.strategy;


import com.ecommerce.api.model.User;
import com.ecommerce.api.token.Jwt;

public interface TokenStrategy {
    Jwt generateToken(User user);
}
