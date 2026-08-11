package org.tradepulse.product_service;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.tradepulse.product_service.ProductFilterRequest;
import org.tradepulse.product_service.ProductService;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/products")
@RequiredArgsConstructor
public class ProductDiscoveryController {

    private final ProductService productService;

    /* ==========================================================
       BROWSE PRODUCTS
    ========================================================== */

    @GetMapping
    public ResponseEntity<Page<ProductSummaryResponse>> getProducts(
            @ModelAttribute ProductFilterRequest filter,
            Pageable pageable) {

        return ResponseEntity.ok(
                productService.getProducts(filter, pageable)
        );
    }

    /* ==========================================================
       PRODUCT DETAILS
    ========================================================== */

    @GetMapping("/{productId}")
    public ResponseEntity<ProductResponse> getProductById(
            @PathVariable UUID productId) {

        return ResponseEntity.ok(
                productService.getProductById(productId)
        );
    }

    /* ==========================================================
       SEARCH
    ========================================================== */

    @GetMapping("/search")
    public ResponseEntity<List<ProductSummaryResponse>> searchProducts(
            @RequestParam String keyword) {

        return ResponseEntity.ok(
                productService.searchProducts(keyword)
        );
    }

    /* ==========================================================
       FEATURED
    ========================================================== */

    @GetMapping("/featured")
    public ResponseEntity<List<ProductSummaryResponse>> featuredProducts() {

        return ResponseEntity.ok(
                productService.getFeaturedProducts()
        );
    }

    /* ==========================================================
       TRENDING
    ========================================================== */

    @GetMapping("/trending")
    public ResponseEntity<List<ProductSummaryResponse>> trendingProducts() {

        return ResponseEntity.ok(
                productService.getTrendingProducts()
        );
    }

    /* ==========================================================
       RECOMMENDED
    ========================================================== */

    @GetMapping("/recommended")
    public ResponseEntity<List<ProductSummaryResponse>> recommendedProducts() {

        return ResponseEntity.ok(
                productService.getRecommendedProducts()
        );
    }

    /* ==========================================================
       NEW ARRIVALS
    ========================================================== */

    @GetMapping("/new-arrivals")
    public ResponseEntity<List<ProductSummaryResponse>> newArrivals() {

        return ResponseEntity.ok(
                productService.getNewArrivals()
        );
    }

    /* ==========================================================
       CATEGORIES
    ========================================================== */

    @GetMapping("/categories")
    public ResponseEntity<List<CategoryResponse>> categories() {

        return ResponseEntity.ok(
                productService.getCategories()
        );
    }

    /* ==========================================================
       BRANDS
    ========================================================== */

    @GetMapping("/brands")
    public ResponseEntity<List<BrandResponse>> brands() {

        return ResponseEntity.ok(
                productService.getBrands()
        );
    }

    /* ==========================================================
       PRODUCTS BY CATEGORY
    ========================================================== */

    @GetMapping("/category/{categoryId}")
    public ResponseEntity<List<ProductSummaryResponse>>
    getProductsByCategory(
            @PathVariable UUID categoryId) {

        return ResponseEntity.ok(
                productService.getProductsByCategory(categoryId)
        );
    }

    /* ==========================================================
       PRODUCTS BY BRAND
    ========================================================== */

    @GetMapping("/brand/{brandId}")
    public ResponseEntity<List<ProductSummaryResponse>>
    getProductsByBrand(
            @PathVariable UUID brandId) {

        return ResponseEntity.ok(
                productService.getProductsByBrand(brandId)
        );
    }

    /* ==========================================================
       LOOKUP BY BARCODE
    ========================================================== */

    @GetMapping("/barcode/{barcode}")
    public ResponseEntity<ProductResponse>
    getProductByBarcode(
            @PathVariable String barcode) {

        return ResponseEntity.ok(
                productService.getProductByBarcode(barcode)
        );
    }

    /* ==========================================================
       LOOKUP BY SKU
    ========================================================== */

    @GetMapping("/sku/{sku}")
    public ResponseEntity<ProductResponse>
    getProductBySku(
            @PathVariable String sku) {

        return ResponseEntity.ok(
                productService.getProductBySku(sku)
        );
    }

    /* ==========================================================
       SIMILAR PRODUCTS
    ========================================================== */

    @GetMapping("/{productId}/similar")
    public ResponseEntity<List<ProductSummaryResponse>>
    similarProducts(
            @PathVariable UUID productId) {

        return ResponseEntity.ok(
                productService.getSimilarProducts(productId)
        );
    }

    /* ==========================================================
       REVIEWS
    ========================================================== */

    @GetMapping("/{productId}/reviews")
    public ResponseEntity<List<ProductReviewResponse>>
    reviews(
            @PathVariable UUID productId) {

        return ResponseEntity.ok(
                productService.getProductReviews(productId)
        );
    }

    /* ==========================================================
       PRODUCT RATING
    ========================================================== */

    @GetMapping("/{productId}/rating")
    public ResponseEntity<ProductRatingResponse>
    rating(
            @PathVariable UUID productId) {

        return ResponseEntity.ok(
                productService.getProductRating(productId)
        );
    }

    /* ==========================================================
       PRODUCT SPECIFICATIONS
    ========================================================== */

    @GetMapping("/{productId}/specifications")
    public ResponseEntity<List<ProductSpecificationResponse>>
    specifications(
            @PathVariable UUID productId) {

        return ResponseEntity.ok(
                productService.getProductSpecifications(productId)
        );
    }

    /* ==========================================================
       PRODUCT IMAGES
    ========================================================== */

    @GetMapping("/{productId}/images")
    public ResponseEntity<List<ProductImageResponse>>
    images(
            @PathVariable UUID productId) {

        return ResponseEntity.ok(
                productService.getProductImages(productId)
        );
    }

}
