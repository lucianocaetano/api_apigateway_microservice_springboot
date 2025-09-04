package microservices.ApiGateway.service;

public interface AuthenticationService {

    String signInAndReturnJWT(String username, String password);
}
