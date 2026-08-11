package org.tradepulse.product_service;

import lombok.Builder;
import lombok.Data;

import java.util.UUID;

@Data
@Builder
public class BrandResponse {

    private UUID id;

    private String name;

    private String description;

    private String logoUrl;

    private String website;

}
