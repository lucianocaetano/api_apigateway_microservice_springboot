package microservices.ApiGateway.request;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

@FeignClient(
    value="payment-service",
    path="/api/v1/payments",
    url="${service.payments.url}"
)
public interface PaymentServiceRequest {

    @PostMapping("{user_id}")
    Object savePayment(@PathVariable String user_id, Object payment);

    @GetMapping("{user_id}")
    Object getAllByUser(@PathVariable("user_id") String user_id);
}
