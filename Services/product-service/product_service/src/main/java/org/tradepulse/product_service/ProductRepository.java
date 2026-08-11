package org.tradepulse.product_service;

import org.springframework.data.repository.query.Param;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import org.tradepulse.product_service.Brand;
import org.tradepulse.product_service.Category;
import org.tradepulse.product_service.Product;
import org.tradepulse.product_service.ProductStatus;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface ProductRepository extends JpaRepository<Product, UUID>, JpaSpecificationExecutor<Product> {

    /* ==========================================================
       PRODUCER
    ========================================================== */

    Page<Product> findByProducerId(UUID producerId, Pageable pageable);

    List<Product> findByProducerId(UUID producerId);

    /* ==========================================================
       LOOKUPS
    ========================================================== */

    Optional<Product> findBySku(String sku);

    Optional<Product> findByBarcode(String barcode);

    boolean existsBySku(String sku);

    boolean existsByBarcode(String barcode);

    /* ==========================================================
       FILTERS
    ========================================================== */

    Page<Product> findByCategory(Category category, Pageable pageable);

    Page<Product> findByBrand(Brand brand, Pageable pageable);

    Page<Product> findByStatus(ProductStatus status, Pageable pageable);

    Page<Product> findByCategoryAndStatus(
            Category category,
            ProductStatus status,
            Pageable pageable
    );

    Page<Product> findByBrandAndStatus(
            Brand brand,
            ProductStatus status,
            Pageable pageable
    );

    /* ==========================================================
       HOME PAGE
    ========================================================== */

    List<Product> findByFeaturedTrue();

    List<Product> findByTrendingTrue();

    List<Product> findByRecommendedTrue();

    /* ==========================================================
       SEARCH
    ========================================================== */

    @Query("""
SELECT p
FROM Product p
WHERE p.status = :status
AND (
    LOWER(p.name) LIKE LOWER(CONCAT('%', :keyword, '%'))
    OR LOWER(p.description) LIKE LOWER(CONCAT('%', :keyword, '%'))
    OR LOWER(p.sku) LIKE LOWER(CONCAT('%', :keyword, '%'))
    OR LOWER(p.barcode) LIKE LOWER(CONCAT('%', :keyword, '%'))
)
""")
    List<Product> searchProducts(
            @Param("keyword") String keyword,
            @Param("status") ProductStatus status
    );

    /* ==========================================================
       DISCOVERY
    ========================================================== */

    List<Product> findTop20ByCategory(Category category);

    List<Product> findTop20ByBrand(Brand brand);

    List<Product> findTop20ByOrderByCreatedAtDesc();

    List<Product> findTop20ByOrderByAverageRatingDesc();

    List<Product> findTop20ByOrderByTotalSalesDesc();
}