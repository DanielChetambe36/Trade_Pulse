package org.tradepulse.courier_service;

import lombok.Builder;
import lombok.Data;

import java.util.UUID;

@Data
@Builder
public class ProofOfDeliveryResponse {

    private UUID id;

    private String recipientName;

    private String recipientPhone;

    private String photoUrl;

    private String signatureUrl;

    private Boolean otpVerified;

}