package org.tradepulse.supplier_service;

import feign.Logger;
import feign.codec.ErrorDecoder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.tradepulse.supplier_service.ExternalServiceException;

@Configuration
public class FeignClientConfig {

    @Bean
    public Logger.Level feignLoggerLevel() {

        return Logger.Level.BASIC;
    }

    @Bean
    public ErrorDecoder errorDecoder() {

        return (methodKey, response) -> {

            String message =
                    "External service request failed: "
                            + methodKey
                            + " [HTTP "
                            + response.status()
                            + "]";

            return new ExternalServiceException(
                    message
            );
        };
    }
}
