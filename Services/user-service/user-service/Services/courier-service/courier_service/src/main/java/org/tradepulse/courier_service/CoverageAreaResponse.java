package org.tradepulse.courier_service;

import lombok.Builder;
import lombok.Data;

import java.util.UUID;

@Data
@Builder
public class CoverageAreaResponse {

    private UUID id;

    private String county;

    private String town;

    private String zone;

    private String postalCode;

    private Boolean active;

}
