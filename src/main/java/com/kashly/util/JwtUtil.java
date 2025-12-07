package com.kashly.util;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;

import java.security.Key;
import java.time.Instant;
import java.util.Date;
import java.util.Map;

public class JwtUtil {
    private static final Key KEY = Keys.hmacShaKeyFor(
        System.getenv().getOrDefault("JWT_SECRET",
            "change-this-dev-secret-change-this-dev-secret").getBytes());

    public static String generate(String subject, Map<String, Object> claims, long ttlSeconds) {
        Instant now = Instant.now();
        return Jwts.builder()
                .setSubject(subject)
                .addClaims(claims)
                .setIssuedAt(Date.from(now))
                .setExpiration(Date.from(now.plusSeconds(ttlSeconds)))
                .signWith(KEY)
                .compact();
    }
}