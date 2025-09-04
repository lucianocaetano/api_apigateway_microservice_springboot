package microservices.ApiGateway.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import microservices.ApiGateway.dtos.PayloadResponse;
import microservices.ApiGateway.models.User;
import microservices.ApiGateway.security.UserDetailsImpl;
import microservices.ApiGateway.service.UserService;

@RestController
@RequestMapping("/api/v1/users")
public class UserController {

    @Autowired
    private UserService userService;

    @GetMapping("/edit-role/{role}")
    public ResponseEntity<PayloadResponse> editRole(
        @AuthenticationPrincipal UserDetailsImpl user,
        @PathVariable User.Role role 
    ) {
        userService.editRole(user.getUsername(), role);

        return ResponseEntity.ok(
            PayloadResponse
                .builder()
                .message("Role edited successfully")
                .build() 
        );
    }

    @GetMapping("/me")
    public ResponseEntity<PayloadResponse> me(
        @AuthenticationPrincipal UserDetailsImpl user
    ){

        return ResponseEntity.ok(
            PayloadResponse.builder()
                .data(user)
                .build()
        );
    }
}
