package com.ecommerce.api.security.token;


import com.ecommerce.api.enums.TokenType;
import com.ecommerce.api.model.User;
import org.springframework.stereotype.Service;

@Service
public class TokenFactory {

    private final AccessTokenStrategy accessTokenStrategy;
    private final RefreshTokenStrategy refreshTokenStrategy;

    public TokenFactory(AccessTokenStrategy a, RefreshTokenStrategy r) {
        this.accessTokenStrategy = a;
        this.refreshTokenStrategy = r;
    }

    public Jwt generateToken(TokenType type, User user) {
        return switch (type) {
            case ACCESS -> accessTokenStrategy.generateToken(user);
            case REFRESH -> refreshTokenStrategy.generateToken(user);
        };
    }
}
