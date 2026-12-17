package org.tradepulse.wishlist_service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestClientException;
import org.tradepulse.wishlist_service.WishlistProperties;
import org.tradepulse.wishlist_service.ProductResponse;
import org.tradepulse.wishlist_service.ResourceNotFoundException;

import java.util.UUID;

@Component
@RequiredArgsConstructor
public class ProductClient {

    private final RestClient restClient;
    private final WishlistProperties properties;

    public ProductResponse getProduct(UUID productId) {
        try {
            return restClient.get()
                    .uri(
                            properties.getProductServiceUrl()
                                    + "/api/products/{id}",
                            productId
                    )
                    .retrieve()
                    .body(ProductResponse.class);

        } catch (HttpClientErrorException.NotFound ex) {

            throw new ResourceNotFoundException(
                    "Product not found: " + productId
            );

        } catch (RestClientException ex) {

            throw new RuntimeException(
                    "Unable to communicate with Product Service.",
                    ex
            );

        }

    }

}
