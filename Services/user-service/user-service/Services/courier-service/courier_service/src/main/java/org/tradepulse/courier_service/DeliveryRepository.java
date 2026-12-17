package org.tradepulse.courier_service;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.tradepulse.courier_service.entity.Delivery;
import org.tradepulse.courier_service.enums.DeliveryStatus;

import java.util.List;
import java.util.UUID;

public interface DeliveryRepository extends
        JpaRepository<Delivery, UUID>,
        JpaSpecificationExecutor<Delivery> {

    List<Delivery> findByDriverId(UUID driverId);

    List<Delivery> findByStatus(DeliveryStatus status);

    Page<Delivery> findByStatus(
            DeliveryStatus status,
            Pageable pageable
    );

    Page<Delivery> findByDriverId(
            UUID driverId,
            Pageable pageable
    );

    long countByStatus(DeliveryStatus status);

}
