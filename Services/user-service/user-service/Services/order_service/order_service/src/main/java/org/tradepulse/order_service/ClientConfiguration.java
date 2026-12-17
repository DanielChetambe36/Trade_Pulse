package org.tradepulse.order_service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestClient;
import org.springframework.web.service.invoker.HttpServiceProxyFactory;
import org.springframework.web.client.support.RestClientAdapter;

@Configuration
public class ClientConfiguration {

    @Bean
    RestClient productRestClient(
            @Value("${services.product.url}") String baseUrl
    ) {

        return RestClient.builder()
                .baseUrl(baseUrl)
                .build();

    }

    @Bean
    ProductClient productClient(
            RestClient productRestClient
    ) {

        HttpServiceProxyFactory factory =
                HttpServiceProxyFactory
                        .builderFor(
                                RestClientAdapter.create(
                                        productRestClient
                                )
                        )
                        .build();

        return factory.createClient(ProductClient.class);

    }

}
