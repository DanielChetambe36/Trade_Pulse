package org.tradepulse.product_service;

import org.springframework.stereotype.Component;
import org.tradepulse.product_service.*;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class ProductMapper {

    /* ==========================================================
       PRODUCT RESPONSE
    ========================================================== */

    public ProductResponse toResponse(Product product) {

        if (product == null) {
            return null;
        }

        return ProductResponse.builder()
                .id(product.getId())
                .name(product.getName())
                .description(product.getDescription())
                .sku(product.getSku())
                .barcode(product.getBarcode())
                .category(product.getCategory() != null ? product.getCategory().getName() : null)
                .brand(product.getBrand() != null ? product.getBrand().getName() : null)
                .price(product.getPrice())
                .stockQuantity(product.getStockQuantity())
                .weight(product.getWeight())
                .unit(product.getUnit())
                .averageRating(product.getAverageRating())
                .totalReviews(product.getTotalReviews())
                .totalSales(product.getTotalSales())
                .status(product.getStatus().name())
                .createdAt(product.getCreatedAt())
                .updatedAt(product.getUpdatedAt())
                .build();
    }

    /* ==========================================================
       PRODUCT SUMMARY
    ========================================================== */

    public ProductSummaryResponse toSummary(Product product) {

        String primaryImage = null;

        if (product.getImages() != null) {

            primaryImage = product.getImages()
                    .stream()
                    .filter(ProductImage::isPrimaryImage)
                    .map(ProductImage::getImageUrl)
                    .findFirst()
                    .orElse(null);

        }

        return ProductSummaryResponse.builder()
                .id(product.getId())
                .name(product.getName())
                .sku(product.getSku())
                .price(product.getPrice())
                .stockQuantity(product.getStockQuantity())
                .averageRating(product.getAverageRating())
                .category(product.getCategory() != null ? product.getCategory().getName() : null)
                .brand(product.getBrand() != null ? product.getBrand().getName() : null)
                .status(product.getStatus().name())
                .primaryImage(primaryImage)
                .build();
    }

    /* ==========================================================
       CATEGORY
    ========================================================== */

    public CategoryResponse toCategory(Category category) {

        return CategoryResponse.builder()
                .id(category.getId())
                .name(category.getName())
                .description(category.getDescription())
                .imageUrl(category.getImageUrl())
                .build();
    }

    /* ==========================================================
       BRAND
    ========================================================== */

    public BrandResponse toBrand(Brand brand) {

        return BrandResponse.builder()
                .id(brand.getId())
                .name(brand.getName())
                .description(brand.getDescription())
                .logoUrl(brand.getLogoUrl())
                .website(brand.getWebsite())
                .build();
    }

    /* ==========================================================
       PRODUCT IMAGE
    ========================================================== */

    public ProductImageResponse toImage(ProductImage image) {

        return ProductImageResponse.builder()
                .id(image.getId())
                .imageUrl(image.getImageUrl())
                .primaryImage(image.isPrimaryImage())
                .displayOrder(image.getDisplayOrder())
                .build();
    }

    /* ==========================================================
       PRODUCT REVIEW
    ========================================================== */

    public ProductReviewResponse toReview(ProductReview review) {

        return ProductReviewResponse.builder()
                .id(review.getId())
                .customerId(review.getCustomerId())
                .rating(review.getRating())
                .review(review.getReview())
                .createdAt(review.getCreatedAt())
                .build();
    }

    /* ==========================================================
       PRODUCT SPECIFICATION
    ========================================================== */

    public ProductSpecificationResponse toSpecification(ProductSpecification specification) {

        return ProductSpecificationResponse.builder()
                .id(specification.getId())
                .key(specification.getSpecificationKey())
                .value(specification.getSpecificationValue())
                .build();
    }

    /* ==========================================================
       LIST HELPERS
    ========================================================== */

    public List<ProductSummaryResponse> toSummaryList(List<Product> products) {

        return products.stream()
                .map(this::toSummary)
                .collect(Collectors.toList());
    }

    public List<CategoryResponse> toCategoryList(List<Category> categories) {

        return categories.stream()
                .map(this::toCategory)
                .collect(Collectors.toList());
    }

    public List<BrandResponse> toBrandList(List<Brand> brands) {

        return brands.stream()
                .map(this::toBrand)
                .collect(Collectors.toList());
    }

    public List<ProductImageResponse> toImageList(List<ProductImage> images) {

        return images.stream()
                .map(this::toImage)
                .collect(Collectors.toList());
    }

    public List<ProductReviewResponse> toReviewList(List<ProductReview> reviews) {

        return reviews.stream()
                .map(this::toReview)
                .collect(Collectors.toList());
    }

    public List<ProductSpecificationResponse> toSpecificationList(
            List<ProductSpecification> specifications) {

        return specifications.stream()
                .map(this::toSpecification)
                .collect(Collectors.toList());
    }

}