package org.tradepulse.product_details;

import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Component;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestClientException;
import org.tradepulse.product_detail_service.ResourceNotFoundException;
import org.tradepulse.product_detail_service.ServiceUnavailableException;

import java.util.List;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Executor;

@Component
@RequiredArgsConstructor
public class ProductServiceClient {

    private final RestClient restClient;
    private final Executor taskExecutor;

    @Value("${services.product.url}")
    private String productServiceUrl;

    /**
     * GET /api/products/{id}
     */
    public ProductResponse getProduct(UUID productId) {
        try {
            return restClient.get()
                    .uri(productServiceUrl + "/api/products/{id}", productId)
                    .retrieve()
                    .body(ProductResponse.class);

        } catch (HttpClientErrorException.NotFound ex) {
            throw new ResourceNotFoundException(
                    "Product not found: " + productId);

        } catch (RestClientException ex) {
            throw new ServiceUnavailableException(
                    "Unable to communicate with Product Service.", ex);
        }
    }

    /**
     * GET /api/products/{id}/reviews
     */
    public List<ReviewResponse> getReviews(UUID productId) {
        try {
            return restClient.get()
                    .uri(productServiceUrl + "/api/products/{id}/reviews", productId)
                    .retrieve()
                    .body(new ParameterizedTypeReference<List<ReviewResponse>>() {});

        } catch (HttpClientErrorException.NotFound ex) {
            throw new ResourceNotFoundException(
                    "Reviews not found for product: " + productId);

        } catch (RestClientException ex) {
            throw new ServiceUnavailableException(
                    "Unable to communicate with Product Service.", ex);
        }
    }

    /**
     * GET /api/products/{id}/variants
     */
    public List<VariantResponse> getVariants(UUID productId) {
        try {
            return restClient.get()
                    .uri(productServiceUrl + "/api/products/{id}/variants", productId)
                    .retrieve()
                    .body(new ParameterizedTypeReference<List<VariantResponse>>() {});

        } catch (HttpClientErrorException.NotFound ex) {
            throw new ResourceNotFoundException(
                    "Variants not found for product: " + productId);

        } catch (RestClientException ex) {
            throw new ServiceUnavailableException(
                    "Unable to communicate with Product Service.", ex);
        }
    }

    /**
     * GET /api/products/{id}/stock
     */
    public StockResponse getStock(UUID productId) {
        try {
            return restClient.get()
                    .uri(productServiceUrl + "/api/products/{id}/stock", productId)
                    .retrieve()
                    .body(StockResponse.class);

        } catch (HttpClientErrorException.NotFound ex) {
            throw new ResourceNotFoundException(
                    "Stock not found for product: " + productId);

        } catch (RestClientException ex) {
            throw new ServiceUnavailableException(
                    "Unable to communicate with Product Service.", ex);
        }
    }

    /**
     * GET /api/products/{id}/sellers
     */
    public List<SellerResponse> getSellers(UUID productId) {
        try {
            return restClient.get()
                    .uri(productServiceUrl + "/api/products/{id}/sellers", productId)
                    .retrieve()
                    .body(new ParameterizedTypeReference<List<SellerResponse>>() {});

        } catch (HttpClientErrorException.NotFound ex) {
            throw new ResourceNotFoundException(
                    "Sellers not found for product: " + productId);

        } catch (RestClientException ex) {
            throw new ServiceUnavailableException(
                    "Unable to communicate with Product Service.", ex);
        }
    }

    /**
     * GET /api/products/{id}/related
     */
    public List<RelatedProductResponse> getRelatedProducts(UUID productId) {
        try {
            return restClient.get()
                    .uri(productServiceUrl + "/api/products/{id}/related", productId)
                    .retrieve()
                    .body(new ParameterizedTypeReference<List<RelatedProductResponse>>() {});

        } catch (HttpClientErrorException.NotFound ex) {
            throw new ResourceNotFoundException(
                    "Related products not found for product: " + productId);

        } catch (RestClientException ex) {
            throw new ServiceUnavailableException(
                    "Unable to communicate with Product Service.", ex);
        }
    }

    /**
     * GET /api/products/{id}/frequently-bought
     */
    public List<RelatedProductResponse> getFrequentlyBoughtTogether(UUID productId) {
        try {
            return restClient.get()
                    .uri(productServiceUrl + "/api/products/{id}/frequently-bought", productId)
                    .retrieve()
                    .body(new ParameterizedTypeReference<List<RelatedProductResponse>>() {});

        } catch (HttpClientErrorException.NotFound ex) {
            throw new ResourceNotFoundException(
                    "Frequently bought together products not found for product: " + productId);

        } catch (RestClientException ex) {
            throw new ServiceUnavailableException(
                    "Unable to communicate with Product Service.", ex);
        }
    }

    // ---------- Async Methods ----------

    public CompletableFuture<ProductResponse> getProductAsync(UUID productId) {
        return CompletableFuture.supplyAsync(
                () -> getProduct(productId),
                taskExecutor
        );
    }

    public CompletableFuture<List<ReviewResponse>> getReviewsAsync(UUID productId) {
        return CompletableFuture.supplyAsync(
                () -> getReviews(productId),
                taskExecutor
        );
    }

    public CompletableFuture<List<VariantResponse>> getVariantsAsync(UUID productId) {
        return CompletableFuture.supplyAsync(
                () -> getVariants(productId),
                taskExecutor
        );
    }

    public CompletableFuture<StockResponse> getStockAsync(UUID productId) {
        return CompletableFuture.supplyAsync(
                () -> getStock(productId),
                taskExecutor
        );
    }

    public CompletableFuture<List<SellerResponse>> getSellersAsync(UUID productId) {
        return CompletableFuture.supplyAsync(
                () -> getSellers(productId),
                taskExecutor
        );
    }

    public CompletableFuture<List<RelatedProductResponse>> getRelatedProductsAsync(UUID productId) {
        return CompletableFuture.supplyAsync(
                () -> getRelatedProducts(productId),
                taskExecutor
        );
    }

    public CompletableFuture<List<RelatedProductResponse>> getFrequentlyBoughtTogetherAsync(UUID productId) {
        return CompletableFuture.supplyAsync(
                () -> getFrequentlyBoughtTogether(productId),
                taskExecutor
        );
    }
}