package microservices.ApiGateway.security;

import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import microservices.ApiGateway.models.User;
import microservices.ApiGateway.service.UserService;
import microservices.ApiGateway.utils.SecurityUtils;

@Service
public class CustomUserDetailsService implements UserDetailsService {

    @Autowired
    private UserService userService;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        
        try {
            User user = userService.getUserByEmail(username);
            
            Set<GrantedAuthority> grantedAuthorities = Set.of(
                SecurityUtils.convertToAuthority(user.getRole().name())
            );

            return new UserDetailsImpl(
                user.getId(),
                username,
                user.getPassword(),
                user,
                grantedAuthorities
            ); 
        } catch (RuntimeException e) {
            throw new UsernameNotFoundException("User not found");
        }
    } 
}
