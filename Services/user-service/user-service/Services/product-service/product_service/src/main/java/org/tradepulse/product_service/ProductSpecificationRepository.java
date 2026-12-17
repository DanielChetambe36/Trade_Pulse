package org.tradepulse.product_service;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.tradepulse.product_service.Product;
import org.tradepulse.product_service.ProductSpecification;

import java.util.List;
import java.util.UUID;

@Repository
public interface ProductSpecificationRepository
        extends JpaRepository<ProductSpecification, UUID> {

    List<ProductSpecification> findByProduct(Product product);

}