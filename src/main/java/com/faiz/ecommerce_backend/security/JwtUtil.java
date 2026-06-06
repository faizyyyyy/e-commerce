package com.faiz.ecommerce_backend.security;

import io.jsonwebtoken.Jwts;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;
import io.jsonwebtoken.security.Keys;

import javax.crypto.SecretKey;
import java.util.Date;

@Component
public class JwtUtil {

    private final SecretKey secretkey=Keys.hmacShaKeyFor("mysecretkeymtsecretkeymysecretkey12345".getBytes());

    public String GenerateToken(String email){
        return Jwts.builder().subject(email).issuedAt(new Date())
                .expiration(new Date(System.currentTimeMillis()+60*60*1000)).signWith(secretkey).compact();
    }

    public String extractUsername(String token){
        return Jwts.parser().verifyWith(secretkey).build()
                .parseSignedClaims(token).getPayload().getSubject();
    }

    public boolean validateToken(String token, UserDetails userDetails){
        String username=extractUsername(token);

        return username.equals(userDetails.getUsername());
    }

}
