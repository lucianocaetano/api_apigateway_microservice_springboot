package microservices.ApiGateway.utils;

import org.springframework.security.core.authority.SimpleGrantedAuthority;

import jakarta.servlet.http.HttpServletRequest;

public class SecurityUtils {

    public static final String ROLE_PREFIX = "ROLE_";
    public static final String AUTH_HEADER = "Authorization";
    public static final String AUTH_TOKEN_TYPE = "Bearer";
    public static final String AUTH_TOKEN_PREFIX = AUTH_TOKEN_TYPE + " ";

    public static SimpleGrantedAuthority convertToAuthority(String role) {
        String formattedRole = 
            role.startsWith(ROLE_PREFIX)? role: ROLE_PREFIX + role;

        return new SimpleGrantedAuthority(formattedRole);
    }

    public static String extractAuthTokenFromRequest(HttpServletRequest request) {
       
        String header = request.getHeader(AUTH_HEADER);

        if (header != null && header.startsWith(AUTH_TOKEN_PREFIX)) {
            return header.substring(AUTH_TOKEN_PREFIX.length());
        }

        return null;
    }
}
