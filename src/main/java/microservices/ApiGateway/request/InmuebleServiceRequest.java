package microservices.ApiGateway.request;

import java.util.List;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

@FeignClient(
    value="inmueble-service",
    path="/api/v1/properties",
    url="${service.inmuebles.url}"
)
public interface InmuebleServiceRequest {

    @PostMapping
    Object saveInmueble(Object inmueble);

    @DeleteMapping("{inmueble_id}")
    Object deleteInmueble(@PathVariable("inmueble_id") String inmueble_id);

    @GetMapping
    List<Object> getAllInmuebles();
}
