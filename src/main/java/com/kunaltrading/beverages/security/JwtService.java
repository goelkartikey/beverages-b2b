package com.kunaltrading.beverages.security;

import com.kunaltrading.beverages.model.User;
import io.jsonwebtoken.*;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.util.Date;

@Service
public class JwtService {

    // Secret key from application.properties (never hardcode secrets!)
    @Value("${jwt.secret}")
    private String secretKey;

    @Value("${jwt.expiration}")
    private long expirationMs;   // e.g. 86400000 = 24 hours

    // Generate a JWT token for a user
    public String generateToken(User user) {
        return Jwts.builder()
                .subject(user.getEmail())               // who the token is for
                .claim("role", user.getRole().name())   // extra data inside token
                .claim("name", user.getFullName())
                .issuedAt(new Date())
                .expiration(new Date(System.currentTimeMillis() + expirationMs))
                .signWith(getSigningKey())              // sign with our secret
                .compact();
    }

    // Extract email from a token
    public String extractEmail(String token) {
        return parseClaims(token).getSubject();
    }

    // Check if token is valid and not expired
    public boolean isTokenValid(String token) {
        try {
            parseClaims(token);  // throws exception if invalid/expired
            return true;
        } catch (JwtException | IllegalArgumentException e) {
            return false;
        }
    }

    private Claims parseClaims(String token) {
        return Jwts.parser()
                .verifyWith(getSigningKey())
                .build()
                .parseSignedClaims(token)
                .getPayload();
    }

    private SecretKey getSigningKey() {
        return Keys.hmacShaKeyFor(secretKey.getBytes());
    }
}