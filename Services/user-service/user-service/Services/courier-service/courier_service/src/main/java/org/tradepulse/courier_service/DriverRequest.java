package org.tradepulse.courier_service;

import lombok.Data;

@Data
public class DriverRequest {

    private String firstName;

    private String lastName;

    private String email;

    private String phoneNumber;

    private String nationalId;

    private String drivingLicense;

}
