package org.tradepulse.supplier_service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.tradepulse.supplier_service.Supplier;

import java.util.UUID;
import java.util.Optional;

public interface SupplierRepository
        extends JpaRepository<Supplier, UUID> {

    /*
     * ==========================================================
     * Identity
     * ==========================================================
     */

    Optional<Supplier> findByUserId(UUID userId);

    boolean existsByUserId(UUID userId);


    /*
     * ==========================================================
     * Business
     * ==========================================================
     */

    boolean existsByBusinessNameIgnoreCase(
            String businessName
    );

    Optional<Supplier> findByBusinessNameIgnoreCase(
            String businessName
    );


    /*
     * ==========================================================
     * Status
     * ==========================================================
     */

    Page<Supplier> findByStatus(
            Supplier.SupplierStatus status,
            Pageable pageable
    );

    Page<Supplier> findByVerificationStatus(
            Supplier.SupplierVerificationStatus verificationStatus,
            Pageable pageable
    );


    /*
     * ==========================================================
     * Active suppliers
     * ==========================================================
     */

    Page<Supplier> findByStatusAndVerificationStatus(
            Supplier.SupplierStatus status,
            Supplier.SupplierVerificationStatus verificationStatus,
            Pageable pageable
    );


    /*
     * ==========================================================
     * Search
     * ==========================================================
     */

    @Query("""
            SELECT s
            FROM Supplier s
            WHERE
                LOWER(s.businessName)
                    LIKE LOWER(CONCAT('%', :keyword, '%'))
                OR
                LOWER(COALESCE(s.description, ''))
                    LIKE LOWER(CONCAT('%', :keyword, '%'))
                OR
                LOWER(COALESCE(s.businessType, ''))
                    LIKE LOWER(CONCAT('%', :keyword, '%'))
            """)
    Page<Supplier> search(
            @Param("keyword") String keyword,
            Pageable pageable
    );


    /*
     * ==========================================================
     * Business type
     * ==========================================================
     */

    Page<Supplier> findByBusinessTypeIgnoreCase(
            String businessType,
            Pageable pageable
    );


    /*
     * ==========================================================
     * Featured suppliers
     *
     * For now rating + order count provide the ranking.
     * Later this can move to a dedicated discovery algorithm.
     * ==========================================================
     */

    @Query("""
            SELECT s
            FROM Supplier s
            WHERE s.status = 'ACTIVE'
              AND s.verificationStatus = 'VERIFIED'
            ORDER BY s.rating DESC,
                     s.totalOrders DESC
            """)
    Page<Supplier> findFeaturedSuppliers(
            Pageable pageable
    );


    /*
     * ==========================================================
     * Trending suppliers
     *
     * Initial implementation uses order volume.
     * We can later introduce time-windowed metrics.
     * ==========================================================
     */

    @Query("""
            SELECT s
            FROM Supplier s
            WHERE s.status = 'ACTIVE'
              AND s.verificationStatus = 'VERIFIED'
            ORDER BY s.totalOrders DESC,
                     s.rating DESC
            """)
    Page<Supplier> findTrendingSuppliers(
            Pageable pageable
    );

    boolean existsByEmailIgnoreCase(
            String email
    );


    Page<Supplier> findByActiveTrue(
            Pageable pageable
    );


    Page<Supplier> findByVerifiedTrue(
            Pageable pageable
    );


    Page<Supplier> findByActiveTrueAndVerifiedTrue(
            Pageable pageable
    );


    Page<Supplier> findByCityIgnoreCase(
            String city,
            Pageable pageable
    );


    Page<Supplier> findByCountryIgnoreCase(
            String country,
            Pageable pageable
    );
}