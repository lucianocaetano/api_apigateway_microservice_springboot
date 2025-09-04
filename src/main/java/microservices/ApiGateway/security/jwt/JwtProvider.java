package microservices.ApiGateway.security.jwt;

import org.springframework.security.core.Authentication;

import jakarta.servlet.http.HttpServletRequest;
import microservices.ApiGateway.models.User;
import microservices.ApiGateway.security.UserDetailsImpl;

public interface JwtProvider {

    String generateToken(UserDetailsImpl userDetails);
    String generateToken(User user);
    boolean isTokenValid(HttpServletRequest req);
    Authentication getAuthentication(HttpServletRequest req);
}
