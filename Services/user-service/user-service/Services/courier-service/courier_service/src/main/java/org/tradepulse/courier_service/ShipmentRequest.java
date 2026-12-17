package org.tradepulse.courier_service;

import lombok.Data;

@Data
public class ShipmentRequest {

    private String senderName;

    private String senderPhone;

    private String senderAddress;

    private String recipientName;

    private String recipientPhone;

    private String recipientAddress;

    private Double weightKg;

    private String packageDescription;

}
