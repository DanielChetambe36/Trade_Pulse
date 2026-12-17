package org.tradepulse.courier_service;

import jakarta.persistence.*;
import lombok.*;
import org.tradepulse.courier_service.enums.ShipmentStatus;

import java.math.BigDecimal;

@Entity
@Table(name = "shipments")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Shipment extends BaseEntity {

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "courier_id")
    private Courier courier;

    @Column(nullable = false, unique = true)
    private String trackingNumber;

    private String senderName;

    private String senderPhone;

    private String senderAddress;

    private String recipientName;

    private String recipientPhone;

    private String recipientAddress;

    @Column(length = 2000)
    private String packageDescription;

    private Double weightKg;

    private BigDecimal shippingCost;

    @Enumerated(EnumType.STRING)
    private ShipmentStatus status;

    @OneToOne(mappedBy = "shipment", cascade = CascadeType.ALL)
    private Delivery delivery;
}
