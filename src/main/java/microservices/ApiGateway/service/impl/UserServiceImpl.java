package microservices.ApiGateway.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import jakarta.transaction.Transactional;
import microservices.ApiGateway.models.User;
import microservices.ApiGateway.models.User.Role;
import microservices.ApiGateway.repository.UserRepository;
import microservices.ApiGateway.service.UserService;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public User saveUser(User user) {
        user.setPassword(
            passwordEncoder.encode(user.getPassword()) 
        );
       
        user.setRole(User.Role.USER);

        return userRepository.save(user);
    }

    @Override
    public User getUserByEmail(String email) {
        User user = userRepository.findByEmail(email).orElse(null);

        return user;
    }

    @Transactional
    @Override
    public User editRole(String email, Role role) {
        userRepository.updateUserRole(email, role);

        return userRepository.findByEmail(email)
            .orElseThrow(()->new RuntimeException("User not found"));
    }
}
