package com.silkandshine.config;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import jakarta.annotation.PostConstruct;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.util.Date;

@Service
public class JwtService {

    private final SecretKey key;
    private final long accessTokenExpiration;
    private final long refreshTokenExpiration;

    private final String rawSecret;

    public JwtService(
            @Value("${app.jwt.secret}") String secret,
            @Value("${app.jwt.access-token-expiration}") long accessTokenExpiration,
            @Value("${app.jwt.refresh-token-expiration}") long refreshTokenExpiration
    ) {
        this.rawSecret = secret;
        this.key = Keys.hmacShaKeyFor(secret.getBytes(StandardCharsets.UTF_8));
        this.accessTokenExpiration = accessTokenExpiration;
        this.refreshTokenExpiration = refreshTokenExpiration;
    }

    @PostConstruct
    void validateSecret() {
        if (rawSecret.contains("change-me") || rawSecret.length() < 32) {
            throw new IllegalStateException(
                    "JWT secret must be changed from default and be at least 32 characters. "
                            + "Set the JWT_SECRET environment variable.");
        }
    }

    public String generateAccessToken(String username) {
        return buildToken(username, accessTokenExpiration, "access");
    }

    public String generateRefreshToken(String username) {
        return buildToken(username, refreshTokenExpiration, "refresh");
    }

    public String extractUsername(String token) {
        return parseClaims(token).getSubject();
    }

    public boolean isTokenValid(String token) {
        try {
            parseClaims(token);
            return true;
        } catch (JwtException e) {
            return false;
        }
    }

    public boolean isAccessToken(String token) {
        try {
            return "access".equals(parseClaims(token).get("type", String.class));
        } catch (JwtException e) {
            return false;
        }
    }

    public boolean isRefreshToken(String token) {
        try {
            return "refresh".equals(parseClaims(token).get("type", String.class));
        } catch (JwtException e) {
            return false;
        }
    }

    private String buildToken(String username, long expiration, String type) {
        Date now = new Date();
        return Jwts.builder()
                .subject(username)
                .claim("type", type)
                .issuedAt(now)
                .expiration(new Date(now.getTime() + expiration))
                .signWith(key)
                .compact();
    }

    private Claims parseClaims(String token) {
        return Jwts.parser()
                .verifyWith(key)
                .build()
                .parseSignedClaims(token)
                .getPayload();
    }
}

/**
 * Handles all JWT operations — creation, parsing, validation. The rest of the auth module calls this service, never touches jjwt directly.
 * Constructor injection — reads the secret and expiration values from application.yml (app.jwt.secret, app.jwt.access-token-expiration, app.jwt.refresh-token-expiration). Converts the secret string into an HMAC SecretKey once at startup.
 * generateAccessToken / generateRefreshToken — both call buildToken with different expiration times and a type claim to distinguish them.
 * buildToken — creates a signed JWT with: sub (username), type (access/refresh), iat (issued at), exp (expiration), signed with HMAC-SHA.
 * extractUsername — pulls the sub claim from a valid token.
 * isTokenValid — tries to parse the token. If parsing succeeds (valid signature + not expired), returns true. Any JwtException (expired, malformed, wrong signature) returns false.
 * isAccessToken / isRefreshToken — checks the type claim. Prevents someone from using a refresh token as an access token or vice versa.
 * parseClaims — single place for token parsing. jjwt automatically validates the signature and checks expiration.
 */
