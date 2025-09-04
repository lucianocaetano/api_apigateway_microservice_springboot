package microservices.ApiGateway.dtos;

import java.util.List;

import lombok.Builder;
import lombok.Getter;

@Builder
@Getter
public class PayloadResponse {

    private Object data;
    private String message;
    private List<String> errors;
}
