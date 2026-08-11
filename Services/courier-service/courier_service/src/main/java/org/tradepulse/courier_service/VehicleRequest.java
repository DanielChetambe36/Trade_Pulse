package org.tradepulse.courier_service;

import lombok.Data;
import org.tradepulse.courier_service.enums.VehicleType;

@Data
public class VehicleRequest {

    private VehicleType type;

    private String registrationNumber;

    private String make;

    private String model;

    private Integer manufactureYear;

    private Integer capacityKg;

}
