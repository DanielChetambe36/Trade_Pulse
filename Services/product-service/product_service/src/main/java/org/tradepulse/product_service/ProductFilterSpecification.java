package org.tradepulse.product_service;

import org.springframework.data.jpa.domain.Specification;

import jakarta.persistence.criteria.Predicate;
import java.util.ArrayList;
import java.util.List;

public final class ProductFilterSpecification {

    private ProductFilterSpecification() {
    }

    public static Specification<Product> filter(ProductFilterRequest filter) {

        return (root, query, cb) -> {

            List<Predicate> predicates = new ArrayList<>();

            if (filter == null) {
                return cb.conjunction();
            }

            if (filter.getCategoryId() != null) {
                predicates.add(
                        cb.equal(
                                root.get("category").get("id"),
                                filter.getCategoryId()
                        )
                );
            }

            if (filter.getBrandId() != null) {
                predicates.add(
                        cb.equal(
                                root.get("brand").get("id"),
                                filter.getBrandId()
                        )
                );
            }

            if (filter.getMinPrice() != null) {
                predicates.add(
                        cb.greaterThanOrEqualTo(
                                root.get("price"),
                                filter.getMinPrice()
                        )
                );
            }

            if (filter.getMaxPrice() != null) {
                predicates.add(
                        cb.lessThanOrEqualTo(
                                root.get("price"),
                                filter.getMaxPrice()
                        )
                );
            }

            if (filter.getKeyword() != null && !filter.getKeyword().isBlank()) {

                String keyword = "%" + filter.getKeyword().toLowerCase() + "%";

                predicates.add(
                        cb.or(
                                cb.like(cb.lower(root.get("name")), keyword),
                                cb.like(cb.lower(root.get("description")), keyword),
                                cb.like(cb.lower(root.get("sku")), keyword)
                        )
                );
            }

            if (filter.getStatus() != null && !filter.getStatus().isBlank()) {
                predicates.add(
                        cb.equal(root.get("status").as(String.class), filter.getStatus())
                );
            }

            if (filter.getFeatured() != null) {
                predicates.add(
                        cb.equal(root.get("featured"), filter.getFeatured())
                );
            }

            if (filter.getRecommended() != null) {
                predicates.add(
                        cb.equal(root.get("recommended"), filter.getRecommended())
                );
            }

            if (filter.getTrending() != null) {
                predicates.add(
                        cb.equal(root.get("trending"), filter.getTrending())
                );
            }

            return cb.and(predicates.toArray(new Predicate[0]));
        };
    }
}