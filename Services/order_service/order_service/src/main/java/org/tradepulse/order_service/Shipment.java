package org.tradepulse.order_service;

import jakarta.persistence.*;
import lombok.*;
import org.tradepulse.order_service.DeliveryStatus;
import org.tradepulse.order_service.ShipmentStatus;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "shipments")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Shipment {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    /**
     * Parent Order
     */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(
            name = "order_id",
            nullable = false
    )
    private Order order;

    /**
     * Shop fulfilling this shipment
     */
    @Column(nullable = false)
    private UUID shopId;

    /**
     * Assigned courier
     */
    private UUID courierId;

    /**
     * Unique shipment reference
     */
    @Column(nullable = false, unique = true)
    private String shipmentNumber;

    /**
     * Courier tracking number
     */
    private String trackingNumber;

    @OneToMany(
            mappedBy = "shipment",
            cascade = CascadeType.ALL,
            orphanRemoval = true
    )
    @Builder.Default
    private List<ShipmentItem> items = new ArrayList<>();

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private ShipmentStatus shipmentStatus;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private DeliveryStatus deliveryStatus;

    /**
     * Destination
     */
    @Column(nullable = false)
    private String deliveryAddress;

    private String deliveryCity;

    private String deliveryCounty;

    private String postalCode;

    /**
     * GPS coordinates
     */
    private Double latitude;

    private Double longitude;

    /**
     * Delivery estimates
     */
    private LocalDateTime estimatedPickupTime;

    private LocalDateTime estimatedDeliveryTime;

    /**
     * Actual timestamps
     */
    private LocalDateTime pickedUpAt;

    private LocalDateTime deliveredAt;

    /**
     * Courier notes
     */
    @Column(length = 1000)
    private String notes;

    @PrePersist
    public void prePersist() {

        if (shipmentStatus == null) {
            shipmentStatus = ShipmentStatus.CREATED;
        }

        if (deliveryStatus == null) {
            deliveryStatus = DeliveryStatus.WAITING;
        }

    }

}