package microservices.ApiGateway.security.jwt.impl;

import java.nio.charset.StandardCharsets;
import java.security.Key;
import java.util.Arrays;
import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.ExpiredJwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import jakarta.servlet.http.HttpServletRequest;
import microservices.ApiGateway.models.User;
import microservices.ApiGateway.security.UserDetailsImpl;
import microservices.ApiGateway.security.jwt.JwtProvider;
import microservices.ApiGateway.utils.SecurityUtils;

public class JwtProviderImpl implements JwtProvider{

    @Value("${app.jwt.secret}")
    private String secret_key;

    @Value("${app.jwt.expiration_in_ms}")
    private long expiration;

    @Override
    public Authentication getAuthentication(HttpServletRequest req) {
        Claims claims = extractAllClaims(req);

        if(claims == null) {
            return null;
        }

        String username = claims.getSubject();
        String id = claims.get("id", String.class);
        Set<GrantedAuthority> authorities = Arrays.stream(
            claims.get("authorities").toString().split(", ")
        ).map(SecurityUtils::convertToAuthority)
        .collect(Collectors.toSet());

        UserDetails user = UserDetailsImpl.builder()
            .username(username)
            .authorities(authorities)
            .id(id)
            .build();

        if(username == null) {
            return null;
        }

        return new UsernamePasswordAuthenticationToken(user, null, authorities); 
    }

    @Override
    public boolean isTokenValid(HttpServletRequest req) throws ExpiredJwtException {
       
        Claims claims = extractAllClaims(req);

        if(claims == null) {
            return false;
        }

        return !claims.getExpiration().before(new java.util.Date());
    }

    @Override
    public String generateToken(UserDetailsImpl user) {
        String authorities = user.getAuthorities()
            .stream()
            .map(authority -> authority.getAuthority())
            .collect(Collectors.joining(", "));

        Key key = Keys.hmacShaKeyFor(
            secret_key.getBytes(StandardCharsets.UTF_8)    
        );

        return Jwts.builder()
            .setSubject(user.getUsername())
            .claim("authorities", authorities)
            .claim("id", user.getId())
            .setExpiration(
                new java.util.Date(System.currentTimeMillis() + expiration)
            )
            .signWith(key, SignatureAlgorithm.HS512)
            .compact();
    }

    @Override
    public String generateToken(User user) {
        Key key = Keys.hmacShaKeyFor(
            secret_key.getBytes(StandardCharsets.UTF_8)
        );

        return Jwts.builder()
            .setSubject(user.getUsername())
            .claim("roles", user.getRole())
            .claim("id", user.getId())
            .setExpiration(
                new java.util.Date(System.currentTimeMillis() + expiration)    
            )
            .signWith(key, SignatureAlgorithm.HS512)
            .compact();
    }

    private Claims extractAllClaims(HttpServletRequest req) throws ExpiredJwtException {
        String token = SecurityUtils.extractAuthTokenFromRequest(req);

        if(token == null) {
            return null;
        }

        Key key = Keys.hmacShaKeyFor(
            secret_key.getBytes(StandardCharsets.UTF_8)    
        );

        return Jwts.parserBuilder()
            .setSigningKey(key)
            .build()
            .parseClaimsJws(token)
            .getBody();
    }
}
