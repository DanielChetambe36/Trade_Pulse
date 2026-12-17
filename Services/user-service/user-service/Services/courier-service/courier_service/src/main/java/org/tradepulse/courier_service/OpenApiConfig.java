package org.tradepulse.courier_service;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI courierOpenAPI() {

        return new OpenAPI()
                .info(
                        new Info()
                                .title("TradePulse Courier Service API")
                                .description("Courier Management API")
                                .version("1.0.0")
                );
    }

}
