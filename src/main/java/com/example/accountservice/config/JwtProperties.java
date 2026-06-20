package com.example.accountservice.config;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "app.jwt")
public record JwtProperties(
        long accessTokenExpirationMinutes,
        long refreshTokenExpirationDays
) {
}
