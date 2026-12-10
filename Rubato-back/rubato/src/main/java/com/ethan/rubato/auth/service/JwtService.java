package com.ethan.rubato.auth.service;


import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.Date;

@Service
public class JwtService {

    private final SecretKey key;
    private final long expirationMinutes;

    // Pas de @RequiredArgsConstructor ici : on doit transformer le texte du .env en clé,
    // donc on écrit le constructeur nous-mêmes.
    public JwtService(@Value("${app.jwt.secret}") String secret,
                      @Value("${app.jwt.expiration-minutes}") long expirationMinutes) {
        this.key = Keys.hmacShaKeyFor(Decoders.BASE64.decode(secret));
        this.expirationMinutes = expirationMinutes;
    }

    public String generateToken(String email) {
        Instant now = Instant.now();
        return Jwts.builder()
                .subject(email)                                                      // à qui appartient le jeton
                .issuedAt(Date.from(now))                                            // créé quand
                .expiration(Date.from(now.plus(expirationMinutes, ChronoUnit.MINUTES))) // expire quand
                .signWith(key)                                                       // la signature
                .compact();                                                          // en texte xxx.yyy.zzz
    }

    // Servira au chapitre 4b : lance une exception si le jeton est falsifié ou expiré.
    public String extractEmail(String token) {
        return Jwts.parser()
                .verifyWith(key)
                .build()
                .parseSignedClaims(token)
                .getPayload()
                .getSubject();
    }
}