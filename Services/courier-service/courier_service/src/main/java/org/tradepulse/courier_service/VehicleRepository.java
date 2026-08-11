package org.tradepulse.courier_service;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.tradepulse.courier_service.entity.Vehicle;

import java.util.List;
import java.util.UUID;

public interface VehicleRepository extends
        JpaRepository<Vehicle, UUID>,
        JpaSpecificationExecutor<Vehicle> {

    boolean existsByRegistrationNumber(String registrationNumber);

    Optional<Vehicle> findByRegistrationNumber(String registrationNumber);

    List<Vehicle> findByCourierId(UUID courierId);

    Page<Vehicle> findByCourierId(
            UUID courierId,
            Pageable pageable
    );

    Page<Vehicle> findByActive(
            Boolean active,
            Pageable pageable
    );

}
