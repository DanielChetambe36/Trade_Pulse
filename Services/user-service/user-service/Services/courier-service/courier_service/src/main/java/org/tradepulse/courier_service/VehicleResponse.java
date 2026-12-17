package org.tradepulse.courier_service;

import lombok.Builder;
import lombok.Data;

import java.util.UUID;

@Data
@Builder
public class VehicleResponse {

    private UUID id;

    private String registrationNumber;

    private String make;

    private String model;

    private String type;

    private Integer manufactureYear;

    private Integer capacityKg;

    private Boolean active;

}
