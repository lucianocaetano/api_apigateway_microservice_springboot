package microservices.ApiGateway.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import microservices.ApiGateway.dtos.PayloadResponse;
import microservices.ApiGateway.exceptions.InvalidTokenException;

@ControllerAdvice
public class AuthControllerAdvice {

    @ExceptionHandler(BadCredentialsException.class)
    public ResponseEntity<PayloadResponse> handleBadCredentials(
        BadCredentialsException e
    ) {

        return new ResponseEntity<>(
            PayloadResponse.builder()
                .message(e.getMessage())
                .build(),
            HttpStatus.UNAUTHORIZED
        );
    }

    @ExceptionHandler(InvalidTokenException.class)
    public ResponseEntity<PayloadResponse> handleExpiredJwtException(
        InvalidTokenException e
    ) {

        return new ResponseEntity<>(
            PayloadResponse.builder()
                .message(e.getMessage())
                .build(),
            HttpStatus.UNAUTHORIZED
        );
    }
}
