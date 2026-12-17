package org.tradepulse.courier_service;

import org.springframework.data.jpa.repository.JpaRepository;
import org.tradepulse.courier_service.entity.ProofOfDelivery;

import java.util.Optional;
import java.util.UUID;

public interface ProofOfDeliveryRepository
        extends JpaRepository<ProofOfDelivery, UUID> {

    Optional<ProofOfDelivery> findByDeliveryId(UUID deliveryId);

}
