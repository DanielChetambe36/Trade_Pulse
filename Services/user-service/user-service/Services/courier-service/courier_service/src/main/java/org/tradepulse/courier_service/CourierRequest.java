package org.tradepulse.courier_service;

import lombok.Data;

@Data
public class CourierRequest {

    private String companyName;

    private String contactPerson;

    private String phoneNumber;

    private String description;

}
