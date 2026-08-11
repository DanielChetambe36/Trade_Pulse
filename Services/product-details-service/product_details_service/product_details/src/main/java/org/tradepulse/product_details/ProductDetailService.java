package org.tradepulse.product_details;

import java.util.List;
import java.util.UUID;

public interface ProductDetailService {

    /**
     * Returns the complete product detail page data.
     */
    ProductDetailResponse getProductDetails(UUID productId);

    /**
     * Individual resources
     */
    ProductResponse getProduct(UUID productId);

    List<ReviewResponse> getReviews(UUID productId);

    List<VariantResponse> getVariants(UUID productId);

    StockResponse getStock(UUID productId);

    List<SellerResponse> getSellers(UUID productId);

    List<RelatedProductResponse> getRelatedProducts(UUID productId);

    List<RelatedProductResponse> getFrequentlyBoughtTogether(UUID productId);

}