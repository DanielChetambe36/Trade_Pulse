package org.tradepulse.payment_service;

import java.util.UUID;

public record UserResponse(

        UUID id,

        String firstName,

        String lastName,

        String email

) {
}
