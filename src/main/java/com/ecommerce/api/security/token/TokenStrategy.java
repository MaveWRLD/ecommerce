package com.ecommerce.api.security.token;


import com.ecommerce.api.model.User;

public interface TokenStrategy {
    Jwt generateToken(User user);
}
