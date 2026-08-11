package org.tradepulse.supplier_service;

import lombok.*;

import java.util.UUID;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UserLoginResponse {

    private String token;

    private String refreshToken;

    private UUID userId;
}
