package microservices.ApiGateway.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

import microservices.ApiGateway.security.UserDetailsImpl;
import microservices.ApiGateway.security.jwt.JwtProvider;
import microservices.ApiGateway.service.AuthenticationService;

@Service
public class AuthenticationServiceImpl implements AuthenticationService {

    @Autowired
    private AuthenticationManager authenticationManager; 

    @Autowired
    private JwtProvider jwtProvider;

    @Override
    public String signInAndReturnJWT(String username, String password) {

        Authentication auth = authenticationManager.authenticate(
            new UsernamePasswordAuthenticationToken(username, password)
        );

        if(auth == null) {
            return null;
        }

        UserDetailsImpl userDetails = (UserDetailsImpl) auth.getPrincipal();

        String jwt  = jwtProvider.generateToken(userDetails);

        return jwt;
    }
}
