package org.tradepulse.product_service;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.tradepulse.product_service.Product;
import org.tradepulse.product_service.ProductImage;

import java.util.List;
import java.util.UUID;

@Repository
public interface ProductImageRepository extends JpaRepository<ProductImage, UUID> {

    List<ProductImage> findByProduct(Product product);

    List<ProductImage> findByProductOrderByDisplayOrderAsc(Product product);

    void deleteByProduct(Product product);

}