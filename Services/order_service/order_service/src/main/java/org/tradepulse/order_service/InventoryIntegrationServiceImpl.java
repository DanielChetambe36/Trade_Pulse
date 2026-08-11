package org.tradepulse.order_service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class InventoryIntegrationServiceImpl
        implements InventoryIntegrationService {

    private final InventoryClient inventoryClient;

    @Override
    public InventoryReservationResponse reserveInventory(
            InventoryReservationRequest request
    ) {

        InventoryReservationResponse response =
                inventoryClient.reserveInventory(request);

        if (response == null || !response.isReserved()) {
            throw new InsufficientInventoryException(
                    response != null
                            ? response.getMessage()
                            : "Unable to reserve inventory."
            );
        }

        return response;

    }

    @Override
    public void releaseInventory(
            UUID reservationId
    ) {

        inventoryClient.releaseInventory(
                reservationId
        );

    }

}