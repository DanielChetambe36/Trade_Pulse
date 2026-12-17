package org.tradepulse.order_service;

import java.util.UUID;

public interface UserIntegrationService {

    void validateCustomer(
            UUID customerId
    );

}
