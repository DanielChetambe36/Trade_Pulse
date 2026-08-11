package org.tradepulse.courier_service;

import lombok.Data;
import org.tradepulse.courier_service.enums.AvailabilityStatus;

@Data
public class AvailabilityRequest {

    private AvailabilityStatus status;

}
