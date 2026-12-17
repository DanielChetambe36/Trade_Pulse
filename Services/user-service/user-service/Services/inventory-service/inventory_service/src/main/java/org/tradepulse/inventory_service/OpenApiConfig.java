package org.tradepulse.inventory_service;

import io.swagger.v3.oas.models.ExternalDocumentation;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI inventoryOpenAPI() {

        return new OpenAPI()

                .info(new Info()

                        .title("TradePulse Inventory Service API")

                        .description("Inventory and Stock Management Service")

                        .version("1.0")

                        .contact(new Contact()

                                .name("TradePulse")

                                .email("support@tradepulse.com")))

                .externalDocs(new ExternalDocumentation()

                        .description("TradePulse Documentation")

                        .url("https://tradepulse.com"));
    }
}
