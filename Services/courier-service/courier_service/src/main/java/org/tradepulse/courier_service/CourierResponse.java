package org.tradepulse.courier_service;

import lombok.Builder;
import lombok.Data;

import java.util.UUID;

@Data
@Builder
public class CourierResponse {

    private UUID id;

    private String companyName;

    private String contactPerson;

    private String email;

    private String phoneNumber;

    private Boolean verified;

    private Double averageRating;

}
