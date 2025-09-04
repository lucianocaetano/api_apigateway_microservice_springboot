package microservices.ApiGateway.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import microservices.ApiGateway.request.InmuebleServiceRequest;

@RestController
@RequestMapping("/api/v1/inmuebles")
public class InmuebleController {

    @Autowired InmuebleServiceRequest inmuebleServiceRequest; 

    @PostMapping
    public ResponseEntity<?> saveInmueble(@RequestBody Object inmueble) {

        return new ResponseEntity<>(
            inmuebleServiceRequest.saveInmueble(inmueble),
            HttpStatus.CREATED
        );
    }

    @DeleteMapping("{inmueble_id}")
    public ResponseEntity<?> deleteInmueble(@PathVariable("inmueble_id") String inmueble_id) {

        return new ResponseEntity<>(
            inmuebleServiceRequest.deleteInmueble(inmueble_id),
            HttpStatus.OK
        );
    }

    @GetMapping
    public ResponseEntity<?> getAllInmuebles() {    
        
        return new ResponseEntity<>(
            inmuebleServiceRequest.getAllInmuebles(),
            HttpStatus.OK
        );
    }
}
