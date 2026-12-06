
package org.example.authservice.Services.JwtUtilities;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;

import java.util.Date;
import java.util.Map;
import java.util.HashMap;
import java.util.function.Function;

@Service
public class JwtService {

    @Value("${jwt.secret}")
    private String secret;

    @Value("${jwt.expiration}")
    private long expiration;


    // 1. Generate signing key.
    private SecretKey getSigningKey() {

        byte[] keyBytes = Decoders.BASE64.decode(secret);

        return Keys.hmacShaKeyFor(keyBytes);
    }


    // 2. Generate JWT.
    public String generateToken(
            UserDetails userDetails,
            Map<String, Object> claims,
            String role
    ) throws Exception {

        Date now = new Date();

        return Jwts.builder()

                .claims(claims)

                .claim("role", role)

                .subject(userDetails.getUsername())

                .issuedAt(now)

                .expiration(
                        new Date(now.getTime() + expiration)
                )

                .signWith(getSigningKey())

                .compact();
    }


    // 3. Extract and verify JWT claims.
    private Claims getClaimsFromToken(String token) {

        return Jwts.parser()

                .verifyWith(getSigningKey())

                .build()

                .parseSignedClaims(token)

                .getPayload();
    }


    // 4. Extract username from JWT.
    public String getUsernameFromToken(String token) {

        return getClaimsFromToken(token).getSubject();
    }


    // 5. Extract role from JWT.
    public String getRoleFromToken(String token) {

        return getClaimsFromToken(token)
                .get("role", String.class);
    }


    // 6. Validate JWT.
    public boolean isValidateToken(
            String token,
            UserDetails userDetails) {

        Claims claims = getClaimsFromToken(token);

        String username = claims.getSubject();

        Date expiryDate = claims.getExpiration();

        return username.equals(userDetails.getUsername())

                && expiryDate != null

                && expiryDate.after(new Date());
    }


    // 7. Check token expiration.
    public Boolean isTokenExpired(String token) {

        Date expirationDate =
                getClaimsFromToken(token).getExpiration();

        return expirationDate.before(new Date());
    }


    // 8. Generic claim extraction.
    public <T> T getPayloadFromToken(
            String token,
            Function<Claims, T> resolver) {

        Claims claims = getClaimsFromToken(token);

        return resolver.apply(claims);
    }


    // 9. Retrieve complete payload.
    public Map<String, Object> getPayloadFromToken(String token) {

        return new HashMap<>(
                getClaimsFromToken(token)
        );
    }


    // 10. Extract username (alternative method).
    public String extractUsername(String token) {

        return getUsernameFromToken(token);
    }
}
