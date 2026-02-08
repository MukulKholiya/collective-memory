package com.mukul.collective_memory.security.jwt;

import com.mukul.collective_memory.enums.OrgRole;
import io.jsonwebtoken.*;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.util.Date;
import java.util.UUID;

@Component
public class JwtUtil {

    private final SecretKey SECRET;

    public JwtUtil(@Value("${security.jwt.secret}") String secret) {
        this.SECRET = Keys.hmacShaKeyFor(
                Decoders.BASE64.decode(secret)
        );
    }

    public String generateToken(
            UUID userId,
            UUID organisationId,
            OrgRole orgRole
    ) {
        return Jwts.builder()
                .setSubject(userId.toString())
                .claim("orgId", organisationId.toString())
                .claim("orgRole", orgRole)
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + 3600_000))
                .signWith(SignatureAlgorithm.HS256, SECRET)
                .compact();
    }

    public Claims validateAndGetClaims(String token) {
        return Jwts.parser()
                .setSigningKey(SECRET)
                .parseClaimsJws(token)
                .getBody();
    }
}
