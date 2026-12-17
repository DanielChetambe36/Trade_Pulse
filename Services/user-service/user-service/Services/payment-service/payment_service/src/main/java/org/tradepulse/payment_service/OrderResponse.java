package org.tradepulse.payment_service;

import java.util.UUID;

public record OrderResponse(

        UUID id,

        String orderNumber,

        String status

) {
}
