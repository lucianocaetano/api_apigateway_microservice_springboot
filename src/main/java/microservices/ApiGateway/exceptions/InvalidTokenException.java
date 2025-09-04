package microservices.ApiGateway.exceptions;

public class InvalidTokenException extends RuntimeException {

    public InvalidTokenException() {
        super("InvalidTokenException");
    }
}
