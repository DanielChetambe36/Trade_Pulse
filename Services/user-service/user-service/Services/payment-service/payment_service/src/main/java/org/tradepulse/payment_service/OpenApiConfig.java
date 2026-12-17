package org.tradepulse.payment_service;

import io.swagger.v3.oas.models.ExternalDocumentation;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI paymentOpenAPI() {
        return new OpenAPI()
                .info(
                        new Info()
                                .title("TradePulse Payment Service API")
                                .description("""
                                        Payment Service for TradePulse Smart Retail Platform.
                                        Features
                                        • Payment Sessions
                                        • Payment Processing
                                        • Refunds
                                        • Receipts
                                        • Invoices
                                        • Payment History
                                        """)
                                .version("v1.0.0")
                                .contact(
                                        new Contact()
                                                .name("TradePulse Technologies")

                                                .email("spport@tradepulse.com")
                                )
                                .license(
                                        new License()
                                                .name("Apache 2.0")
                                )
                )
                .externalDocs(
                        new ExternalDocumentation()
                                .description("TradePulse Documentation")
                                .url("https://tradepulse.dev/docs")
                );
    }

}
