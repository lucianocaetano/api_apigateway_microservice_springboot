package microservices.ApiGateway.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import microservices.ApiGateway.request.PaymentServiceRequest;
import microservices.ApiGateway.security.UserDetailsImpl;

@RestController
@RequestMapping("/api/v1/payments")
public class PaymentController {

    @Autowired
    private PaymentServiceRequest paymentServiceRequest;

    @GetMapping
    public ResponseEntity<?> getAllPayments(@AuthenticationPrincipal UserDetailsImpl user) {

        return new ResponseEntity<>(
            paymentServiceRequest.getAllByUser(user.getId()),
            HttpStatus.OK
        );
    }
    
    @PostMapping
    public ResponseEntity<?> savePayment(
        @AuthenticationPrincipal UserDetailsImpl user,
        @RequestBody Object payment
    ) {

        return new ResponseEntity<>(
            paymentServiceRequest.savePayment(user.getId(), payment),
            HttpStatus.OK
        );    
    }
}
