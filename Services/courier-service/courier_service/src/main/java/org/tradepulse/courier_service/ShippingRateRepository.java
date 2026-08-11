package org.tradepulse.courier_service;

import org.springframework.data.jpa.repository.JpaRepository;
import org.tradepulse.courier_service.entity.ShippingRate;

import java.util.UUID;

public interface ShippingRateRepository extends
        JpaRepository<ShippingRate, UUID>,
        JpaSpecificationExecutor<ShippingRate> {

    Optional<ShippingRate> findByNameAndRegion(
            String name,
            String region
    );

    List<ShippingRate> findByActiveTrue();

    List<ShippingRate> findByRegion(String region);

    Optional<ShippingRate> findFirstByRegionAndActiveTrue(
            String region
    );

}
