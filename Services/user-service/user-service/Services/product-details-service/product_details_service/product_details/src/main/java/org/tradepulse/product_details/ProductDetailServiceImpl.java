package org.tradepulse.product_details_service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.tradepulse.product_details.ProductServiceClient;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class ProductDetailServiceImpl implements ProductDetailService {

    private final ProductServiceClient productServiceClient;

    @Override
    public ProductDetailResponse getProductDetails(UUID productId) {

        CompletableFuture<ProductResponse> product =
                productServiceClient.getProductAsync(productId);

        CompletableFuture<StockResponse> stock =
                productServiceClient.getStockAsync(productId);

        CompletableFuture<List<ReviewResponse>> reviews =
                productServiceClient.getReviewsAsync(productId);

        CompletableFuture<List<VariantResponse>> variants =
                productServiceClient.getVariantsAsync(productId);

        CompletableFuture<List<SellerResponse>> sellers =
                productServiceClient.getSellersAsync(productId);

        CompletableFuture<List<RelatedProductResponse>> related =
                productServiceClient.getRelatedProductsAsync(productId);

        CompletableFuture<List<RelatedProductResponse>> frequentlyBought =
                productServiceClient.getFrequentlyBoughtTogetherAsync(productId);

        CompletableFuture.allOf(
                product,
                stock,
                reviews,
                variants,
                sellers,
                related,
                frequentlyBought
        ).join();
        return ProductDetailResponse.builder()
                .product(product.join())
                .stock(stock.join())
                .reviews(reviews.join())
                .variants(variants.join())
                .sellers(sellers.join())
                .relatedProducts(related.join())
                .frequentlyBoughtTogether(frequentlyBought.join())
                .build();
    }

    @Override
    public ProductResponse getProduct(UUID productId) {
        return productServiceClient.getProduct(productId);
    }

    @Override
    public List<ReviewResponse> getReviews(UUID productId) {
        return productServiceClient.getReviews(productId);
    }

    @Override
    public List<VariantResponse> getVariants(UUID productId) {
        return productServiceClient.getVariants(productId);
    }

    @Override
    public StockResponse getStock(UUID productId) {
        return productServiceClient.getStock(productId);
    }

    @Override
    public List<SellerResponse> getSellers(UUID productId) {
        return productServiceClient.getSellers(productId);
    }

    @Override
    public List<RelatedProductResponse> getRelatedProducts(UUID productId) {
        return productServiceClient.getRelatedProducts(productId);
    }

    @Override
    public List<RelatedProductResponse> getFrequentlyBoughtTogether(UUID productId) {
        return productServiceClient.getFrequentlyBoughtTogether(productId);
    }

}
