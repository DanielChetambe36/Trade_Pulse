package org.tradepulse.courier_service;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.tradepulse.courier_service.entity.CoverageArea;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface CoverageAreaRepository extends
        JpaRepository<CoverageArea, UUID>,
        JpaSpecificationExecutor<CoverageArea> {

    List<CoverageArea> findByCourierId(UUID courierId);

    List<CoverageArea> findByCountyIgnoreCase(String county);

    List<CoverageArea> findByTownIgnoreCase(String town);

    Optional<CoverageArea> findByCountyIgnoreCaseAndTownIgnoreCase(
            String county,
            String town
    );

    boolean existsByCourierIdAndCountyIgnoreCaseAndTownIgnoreCase(
            UUID courierId,
            String county,
            String town
    );

    List<CoverageArea> findByActiveTrue();

}