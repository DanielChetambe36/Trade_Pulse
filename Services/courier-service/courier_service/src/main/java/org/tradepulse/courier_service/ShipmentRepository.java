package org.tradepulse.courier_service;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.tradepulse.courier_service.entity.Shipment;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface ShipmentRepository extends
        JpaRepository<Shipment, UUID>,
        JpaSpecificationExecutor<Shipment> {

    Optional<Shipment> findByTrackingNumber(String trackingNumber);

    List<Shipment> findByCourierId(UUID courierId);

}
