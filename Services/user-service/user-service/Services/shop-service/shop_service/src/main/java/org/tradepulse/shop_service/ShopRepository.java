package org.tradepulse.shop_service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import org.tradepulse.shop_service.Shop;
import org.tradepulse.shop_service.ShopStatus;

import java.util.List;
import java.util.Optional;

@Repository
public interface ShopRepository extends JpaRepository<Shop, Long> {

    Optional<Shop> findByEmail(String email);

    Optional<Shop> findByPhone(String phone);

    Optional<Shop> findByShopName(String shopName);

    boolean existsByEmail(String email);

    boolean existsByPhone(String phone);

    boolean existsByShopName(String shopName);

    Optional<Shop> findByOwnerId(Long ownerId);

    List<Shop> findByStatus(ShopStatus status);

    Page<Shop> findByStatus(ShopStatus status, Pageable pageable);

    Page<Shop> findByCategoryIgnoreCase(
            String category,
            Pageable pageable
    );

    Page<Shop> findByVerifiedTrue(
            Pageable pageable
    );

    Page<Shop> findByStatusAndVerifiedTrue(
            ShopStatus status,
            Pageable pageable
    );

    boolean existsByOwnerId(Long ownerId);

    Optional<Shop> findByIdAndDeletedFalse(Long id);

    Page<Shop> findByDeletedFalse(Pageable pageable);

    Page<Shop> findByStatusAndDeletedFalse(
            ShopStatus status,
            Pageable pageable
    );

    Optional<Shop> findByOwnerIdAndDeletedFalse(Long ownerId);

    @Query(value = """
        SELECT *,
        (
        6371 *
        acos(
        cos(radians(:latitude))
        *
        cos(radians(latitude))
        *
        cos(radians(longitude)-radians(:longitude))
        +
        sin(radians(:latitude))
        *
        sin(radians(latitude))
        )
        ) AS distance
        
        FROM shops
        
        WHERE status='ACTIVE'
        HAVING distance <= :radius
        ORDER BY distance
        """,
                    countQuery = """
        SELECT COUNT(*)
        FROM shops
        WHERE status='ACTIVE'
        """,
            nativeQuery = true)
    Page<Shop> findNearbyShops(
            Double latitude,
            Double longitude,
            Double radius,
            Pageable pageable
    );

    @Query("""
            SELECT s
            FROM Shop s
            WHERE LOWER(s.shopName) LIKE LOWER(CONCAT('%', :keyword, '%'))
               OR LOWER(s.category) LIKE LOWER(CONCAT('%', :keyword, '%'))
               OR LOWER(s.description) LIKE LOWER(CONCAT('%', :keyword, '%'))
           """)
    Page<Shop> search(String keyword, Pageable pageable);
}