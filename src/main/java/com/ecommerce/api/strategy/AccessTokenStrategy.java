package com.ecommerce.api.strategy;

import com.ecommerce.api.enums.TokenType;
import com.ecommerce.api.model.User;
import com.ecommerce.api.token.Jwt;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.Set;


@Service
public class AccessTokenStrategy implements TokenStrategy {

    @Value("${application.security.jwt.secret-key}")
    private String secretKey;

    @Value("${application.security.jwt.expiration}")
    long ACCESS_EXPIRATION;

    @Override
    public Jwt generateToken(User user) {

        var userRoles = Set.of(user.getRole());

        var claims = Jwts.claims()
                .subject(user.getId().toString())
                .add("token_type", TokenType.ACCESS)
                .add("email", user.getEmail())
                .add("roles", userRoles)
                .issuedAt(new Date())
                .expiration(new Date(System.currentTimeMillis() + 1000 * ACCESS_EXPIRATION))
                .build();

        return new Jwt(claims, Keys.hmacShaKeyFor(secretKey.getBytes()));
    }
}
