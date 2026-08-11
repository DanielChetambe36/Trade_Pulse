package org.tradepulse.courier_service;

import lombok.Data;

@Data
public class CoverageAreaRequest {

    private String county;

    private String town;

    private String zone;

    private String postalCode;

}
