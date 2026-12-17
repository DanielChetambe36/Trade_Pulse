package org.tradepulse.courier_service;

import lombok.Builder;
import lombok.Data;

import java.util.UUID;

@Data
@Builder
public class ReturnResponse {

    private UUID id;

    private UUID shipmentId;

    private String status;

    private String reason;

    private String remarks;

}
