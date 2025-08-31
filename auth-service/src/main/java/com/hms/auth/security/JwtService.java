package com.hms.auth.security;
import io.jsonwebtoken.*;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Service;
import java.security.Key;
import java.util.Date;
import java.util.Map;
@Service
public class JwtService {
  private final Key key = Keys.hmacShaKeyFor("super-secret-key-change-me-please-please".getBytes());
  public String generate(String subject, Map<String,Object> claims, long ttlMillis) {
    return Jwts.builder()
      .setSubject(subject).setClaims(claims)
      .setIssuedAt(new Date()).setExpiration(new Date(System.currentTimeMillis()+ttlMillis))
      .signWith(key, SignatureAlgorithm.HS256).compact();
  }
  public Jws<Claims> parse(String token) {
    return Jwts.parserBuilder().setSigningKey(key).build().parseClaimsJws(token);
  }
}
