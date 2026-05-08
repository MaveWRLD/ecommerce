package com.ecommerce.api.controller.v1;

import com.ecommerce.api.doc.AuthApi;
import com.ecommerce.api.dto.request.LoginRequest;
import com.ecommerce.api.dto.response.JwtResponse;
import com.ecommerce.api.enums.TokenType;
import com.ecommerce.api.security.token.TokenFactory;
import com.ecommerce.api.model.User;
import com.ecommerce.api.service.UserService;
import com.ecommerce.api.security.token.Jwt;
import com.ecommerce.api.security.token.JwtParser;
import com.ecommerce.api.security.token.TokenBlacklistService;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController implements AuthApi {

    private final AuthenticationManager authenticationManager;
    private final UserService userService;
    private final TokenFactory tokenFactory;
    private final JwtParser jwtParser;
    private final TokenBlacklistService blacklistService;

    public AuthController(AuthenticationManager authenticationManager, UserService userService, TokenFactory tokenFactory, JwtParser jwtParser, TokenBlacklistService blacklistService) {
        this.authenticationManager = authenticationManager;
        this.userService = userService;
        this.tokenFactory = tokenFactory;
        this.jwtParser = jwtParser;
        this.blacklistService = blacklistService;
    }

    @Override
    @PostMapping("/login")
    public ResponseEntity<JwtResponse> login(
            @Valid @RequestBody LoginRequest request,
            HttpServletResponse response
    ) {
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.getEmail(),
                        request.getPassword()
                )
        );

        User user = userService.findByEmail(request.getEmail()).orElseThrow();

        Jwt accessToken = tokenFactory.generateToken(TokenType.ACCESS, user);

        Jwt refreshToken = tokenFactory.generateToken(TokenType.REFRESH, user);

        var cookie = new Cookie("refreshToken", refreshToken.toString());
        cookie.setHttpOnly(true);
        cookie.setPath("/api/auth/refresh");
        cookie.setMaxAge(7 * 24 * 60 * 60);
        cookie.setSecure(true);
        response.addCookie(cookie);

        return ResponseEntity.ok(new JwtResponse(accessToken.toString()));
    }

    @Override
    @PostMapping("/refresh")
    public ResponseEntity<JwtResponse> refreshToken(
            @CookieValue("refreshToken") String refreshToken) {
        var jwt = jwtParser.parseToken(refreshToken);
        if (jwt == null || jwt.isExpired()) {
            return ResponseEntity.status(401).build();
        }

        if (TokenType.ACCESS.equals(jwt.getTokenType())) {
            return ResponseEntity.status(401).build();
        }

        Long userId = jwt.getUserId();
        User user = userService.findByUserId(userId);
        Jwt accessToken = tokenFactory.generateToken(TokenType.ACCESS, user);

        return ResponseEntity.ok(new JwtResponse(accessToken.toString()));
    }

    @Override
    @PostMapping("/logout")
    public ResponseEntity<Void> logout(
            @RequestHeader(value = "Authorization", required = false) String authHeader,
            @CookieValue(value = "refreshToken", required = false) String refreshToken,
            HttpServletResponse response
    ) {

        if (authHeader != null && authHeader.startsWith("Bearer ")) {
            String accessToken = authHeader.substring(7);
            Jwt jwt = jwtParser.parseToken(accessToken);

            if (jwt != null && !jwt.isExpired()) {
                blacklistService.blacklist(accessToken, jwt.getExpiresAt());
            }
        }

        if (refreshToken != null) {
            Jwt jwt = jwtParser.parseToken(refreshToken);

            if (jwt != null && !jwt.isExpired()) {
                blacklistService.blacklist(refreshToken, jwt.getExpiresAt());
            }

            Cookie cookie = new Cookie("refreshToken", null);
            cookie.setHttpOnly(true);
            cookie.setSecure(true);
            cookie.setPath("/api/auth/refresh");
            cookie.setMaxAge(0);
            response.addCookie(cookie);
        }

        return ResponseEntity.noContent().build();
    }
}
