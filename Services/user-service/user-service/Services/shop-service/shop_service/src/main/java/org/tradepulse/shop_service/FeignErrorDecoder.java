package org.tradepulse.shop_service;
import feign.Response;
import feign.codec.ErrorDecoder;
import org.springframework.stereotype.Component;

@Component
public class FeignErrorDecoder implements ErrorDecoder {

    @Override
    public Exception decode(
            String methodKey,
            Response response) {

        return switch (response.status()) {

            case 400 -> new BadRequestException(
                    "Bad request to downstream service");

            case 401 -> new UnauthorizedException(
                    "Unauthorized");

            case 403 -> new ForbiddenException(
                    "Forbidden");

            case 404 -> new ResourceNotFoundException(
                    "Resource not found");

            default -> new RuntimeException(
                    "Feign request failed");
        };

    }

}