package org.tradepulse.product_service;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import org.tradepulse.product_service.Product;
import org.tradepulse.product_service.ProductReview;

import java.util.List;
import java.util.UUID;

@Repository
public interface ProductReviewRepository
        extends JpaRepository<ProductReview, UUID> {

    List<ProductReview> findByProductOrderByCreatedAtDesc(
            Product product
    );

    long countByProduct(Product product);

    @Query("""
        SELECT COALESCE(AVG(r.rating),0)
        FROM ProductReview r
        WHERE r.product = :product
    """)
    Double getAverageRating(Product product);

}