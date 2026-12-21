
package org.tradepulse.product_service;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Entity
@Table(
        name = "products",
        indexes = {
                @Index(name = "idx_product_name", columnList = "name"),
                @Index(name = "idx_product_sku", columnList = "sku"),
                @Index(name = "idx_product_barcode", columnList = "barcode"),
                @Index(name = "idx_product_category", columnList = "category_id"),
                @Index(name = "idx_product_brand", columnList = "brand_id"),
                @Index(name = "idx_product_status", columnList = "status")
        }
)
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Product {

    // ==========================================================
    // PRIMARY KEY
    // ==========================================================

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    // ==========================================================
    // BASIC PRODUCT INFORMATION
    // ==========================================================

    @Column(nullable = false, length = 255)
    private String name;

    @Column(length = 3000)
    private String description;

    @Column(nullable = false, length = 120)
    private String sku;

    @Column(length = 120)
    private String barcode;

    // ==========================================================
    // CATEGORY AND BRAND
    // ==========================================================

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "category_id")
    private Category category;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "brand_id")
    private Brand brand;

    // ==========================================================
    // PRICING AND INVENTORY
    // ==========================================================

    @Column(nullable = false, precision = 12, scale = 2)
    private BigDecimal price;

    @Builder.Default
    @Column(nullable = false)
    private Integer stockQuantity = 0;

    @Column(precision = 12, scale = 3)
    private BigDecimal weight;

    @Column(length = 50)
    private String unit;

    // ==========================================================
    // PRODUCT PERFORMANCE METRICS
    // ==========================================================

    @Builder.Default
    @Column(nullable = false)
    private Double averageRating = 0.0;

    @Builder.Default
    @Column(nullable = false)
    private Long totalReviews = 0L;

    @Builder.Default
    @Column(nullable = false)
    private Long totalSales = 0L;

    // ==========================================================
    // PRODUCT STATUS
    // ==========================================================

    @Builder.Default
    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 30)
    private ProductStatus status = ProductStatus.ACTIVE;

    // ==========================================================
    // PRODUCT IMAGES
    // ==========================================================

    @OneToMany(
            mappedBy = "product",
            cascade = CascadeType.ALL,
            orphanRemoval = true
    )
    @Builder.Default
    private List<ProductImage> images = new ArrayList<>();

    // ==========================================================
    // PRODUCT REVIEWS
    // ==========================================================

    @OneToMany(mappedBy = "product")
    @Builder.Default
    private List<ProductReview> reviews = new ArrayList<>();

    // ==========================================================
    // PRODUCT SPECIFICATIONS
    // ==========================================================

    @OneToMany(
            mappedBy = "product",
            cascade = CascadeType.ALL,
            orphanRemoval = true
    )
    @Builder.Default
    private List<ProductSpecification> specifications =
            new ArrayList<>();


    // ==========================================================
    // PRODUCT OWNERSHIP
    // ==========================================================

    @Column(name = "producer_id")
    private UUID producerId;

    // ==========================================================
    // PRODUCT DISCOVERY AND VISIBILITY
    // ==========================================================

    @Builder.Default
    @Column(nullable = false)
    private boolean featured = false;

    @Builder.Default
    @Column(nullable = false)
    private boolean trending = false;

    @Builder.Default
    @Column(nullable = false)
    private boolean recommended = false;


    // ==========================================================
    // TIMESTAMPS
    // ==========================================================

    @Column(nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @Column(nullable = false)
    private LocalDateTime updatedAt;

    @PrePersist
    public void prePersist() {

        LocalDateTime now = LocalDateTime.now();

        createdAt = now;
        updatedAt = now;

        if (stockQuantity == null) {
            stockQuantity = 0;
        }

        if (averageRating == null) {
            averageRating = 0.0;
        }

        if (totalReviews == null) {
            totalReviews = 0L;
        }

        if (totalSales == null) {
            totalSales = 0L;
        }

        if (status == null) {
            status = ProductStatus.ACTIVE;
        }
    }

    @PreUpdate
    public void preUpdate() {
        updatedAt = LocalDateTime.now();
    }

    // ==========================================================
    // RELATIONSHIP HELPER METHODS
    // ==========================================================

    public void addImage(ProductImage image) {
        images.add(image);
        image.setProduct(this);
    }

    public void removeImage(ProductImage image) {
        images.remove(image);
        image.setProduct(null);
    }

    public void addReview(ProductReview review) {
        reviews.add(review);
        review.setProduct(this);
    }

    public void addSpecification(
            ProductSpecification specification) {

        specifications.add(specification);
        specification.setProduct(this);
    }

    public void removeSpecification(
            ProductSpecification specification) {

        specifications.remove(specification);
        specification.setProduct(null);
    }
}
