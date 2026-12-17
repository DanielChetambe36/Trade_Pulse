package org.tradepulse.shop_service;

import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class VerificationResponse {

    private Long shopId;

    private String status;

    private String message;
}
