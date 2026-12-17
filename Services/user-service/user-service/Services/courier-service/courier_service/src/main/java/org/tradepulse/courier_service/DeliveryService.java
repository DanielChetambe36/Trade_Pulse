package org.tradepulse.courier_service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.tradepulse.courier_service.dto.delivery.DeliveryResponse;

import java.util.UUID;

public interface DeliveryService {

    DeliveryResponse acceptDelivery(UUID deliveryId);

    DeliveryResponse rejectDelivery(UUID deliveryId);

    DeliveryResponse pickup(UUID deliveryId);

    DeliveryResponse inTransit(UUID deliveryId);

    DeliveryResponse deliver(UUID deliveryId);

    Page<DeliveryResponse> assignedDeliveries(Pageable pageable);

    Page<DeliveryResponse> deliveryHistory(Pageable pageable);

}
