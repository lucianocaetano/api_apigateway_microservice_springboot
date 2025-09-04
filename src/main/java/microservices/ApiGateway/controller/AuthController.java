package microservices.ApiGateway.controller;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import microservices.ApiGateway.dtos.CredentialsDto;
import microservices.ApiGateway.dtos.PayloadResponse;
import microservices.ApiGateway.dtos.RegisterDataDto;
import microservices.ApiGateway.models.User;
import microservices.ApiGateway.security.jwt.JwtProvider;
import microservices.ApiGateway.service.AuthenticationService;
import microservices.ApiGateway.service.UserService;

@RestController
@RequestMapping("/api/v1/auth")
public class AuthController {

    @Autowired
    private AuthenticationService authenticationService;
  
    @Autowired
    private UserService userService;

    @Autowired
    private JwtProvider jwtProvider;

    @PostMapping("/login")
    public ResponseEntity<PayloadResponse> signInAndReturnJWT(@RequestBody CredentialsDto credentials) {

        String token = authenticationService.signInAndReturnJWT(
            credentials.getUsername(), 
            credentials.getPassword()
        );

        return new ResponseEntity<>(
            PayloadResponse.builder()
                .data(Map.of(
                    "token", token
                ))
                .build(),
            HttpStatus.OK 
        );
    }

    @PostMapping("/register")
    public ResponseEntity<PayloadResponse> register(@RequestBody RegisterDataDto data) {
        System.out.println(data);
        if(!data.getPassword().equals(data.getPassword_confirmed())){
            return new ResponseEntity<>(PayloadResponse.builder().errors(
                List.of("Passwords don't match")
            ).build(), HttpStatus.BAD_REQUEST);
        }

        User user = userService.getUserByEmail(data.getEmail());

        if(user != null) {
            return new ResponseEntity<>(PayloadResponse.builder().errors(
                List.of("User already exists")
            ).build(), HttpStatus.BAD_REQUEST);
        }

        User data_user = User.builder()
            .email(data.getEmail())
            .username(data.getUsername())
            .password(data.getPassword())
            .build();

        User saveUser = userService.saveUser(data_user);

        Map<String, ?> res = Map.of(
            "user", saveUser,
            "token", jwtProvider.generateToken(saveUser) 
        );

        return new ResponseEntity<>(
            PayloadResponse.builder()
                .data(res)
                .build(),
            HttpStatus.CREATED 
        );
    }
}
