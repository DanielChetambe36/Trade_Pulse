package org.tradepulse.supplier_service;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.tradepulse.supplier_service.SupplierAddress;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface SupplierAddressRepository
        extends JpaRepository<SupplierAddress, UUID> {

    /*
     * ==========================================================
     * Supplier addresses
     * ==========================================================
     */

    List<SupplierAddress> findBySupplierId(
            UUID supplierId
    );

    List<SupplierAddress> findBySupplierIdAndActiveTrue(
            UUID supplierId
    );


    /*
     * ==========================================================
     * Primary address
     * ==========================================================
     */

    Optional<SupplierAddress>
    findBySupplierIdAndPrimaryTrue(
            UUID supplierId
    );


    /*
     * ==========================================================
     * Address type
     * ==========================================================
     */

    List<SupplierAddress>
    findBySupplierIdAndAddressType(
            UUID supplierId,
            SupplierAddress.AddressType addressType
    );


    /*
     * ==========================================================
     * Nearby suppliers
     *
     * Initial simple bounding-box query.
     *
     * A proper geospatial implementation can later use
     * PostGIS or another location service.
     * ==========================================================
     */

    @Query("""
            SELECT a
            FROM SupplierAddress a
            WHERE a.active = true
              AND a.latitude BETWEEN :minLatitude
                                AND :maxLatitude
              AND a.longitude BETWEEN :minLongitude
                                 AND :maxLongitude
            """)
    List<SupplierAddress> findNearbyAddresses(
            @Param("minLatitude")
            Double minLatitude,

            @Param("maxLatitude")
            Double maxLatitude,

            @Param("minLongitude")
            Double minLongitude,

            @Param("maxLongitude")
            Double maxLongitude
    );
}
