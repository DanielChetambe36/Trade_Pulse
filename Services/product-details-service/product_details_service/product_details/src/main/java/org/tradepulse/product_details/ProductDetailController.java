package org.tradepulse.product_details;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.tradepulse.product_details.ProductDetailService;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/product-details")
@RequiredArgsConstructor
public class ProductDetailController {

    private final ProductDetailService productDetailService;

    /**
     * Returns the complete product details page.
     */
    @GetMapping("/{productId}")
    public ResponseEntity<ProductDetailResponse> getProductDetails(
            @PathVariable UUID productId) {

        return ResponseEntity.ok(
                productDetailService.getProductDetails(productId)
        );
    }

    /**
     * Product information
     */
    @GetMapping("/{productId}/product")
    public ResponseEntity<ProductResponse> getProduct(
            @PathVariable UUID productId) {

        return ResponseEntity.ok(
                productDetailService.getProduct(productId)
        );
    }

    /**
     * Reviews
     */
    @GetMapping("/{productId}/reviews")
    public ResponseEntity<List<ReviewResponse>> getReviews(
            @PathVariable UUID productId) {

        return ResponseEntity.ok(
                productDetailService.getReviews(productId)
        );
    }

    /**
     * Variants
     */
    @GetMapping("/{productId}/variants")
    public ResponseEntity<List<VariantResponse>> getVariants(
            @PathVariable UUID productId) {

        return ResponseEntity.ok(
                productDetailService.getVariants(productId)
        );
    }

    /**
     * Stock
     */
    @GetMapping("/{productId}/stock")
    public ResponseEntity<StockResponse> getStock(
            @PathVariable UUID productId) {

        return ResponseEntity.ok(
                productDetailService.getStock(productId)
        );
    }

    /**
     * Sellers
     */
    @GetMapping("/{productId}/sellers")
    public ResponseEntity<List<SellerResponse>> getSellers(
            @PathVariable UUID productId) {

        return ResponseEntity.ok(
                productDetailService.getSellers(productId)
        );
    }

    /**
     * Related Products
     */
    @GetMapping("/{productId}/related")
    public ResponseEntity<List<RelatedProductResponse>> getRelatedProducts(
            @PathVariable UUID productId) {

        return ResponseEntity.ok(
                productDetailService.getRelatedProducts(productId)
        );
    }

    /**
     * Frequently Bought Together
     */
    @GetMapping("/{productId}/frequently-bought")
    public ResponseEntity<List<RelatedProductResponse>> getFrequentlyBoughtTogether(
            @PathVariable UUID productId) {

        return ResponseEntity.ok(
                productDetailService.getFrequentlyBoughtTogether(productId)
        );
    }

}
