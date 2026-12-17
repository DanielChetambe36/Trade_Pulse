package org.tradepulse.order_service;

import jakarta.persistence.*;
import lombok.*;
import org.tradepulse.order_service.FulfillmentStatus;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "fulfillment_groups")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class FulfillmentGroup {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    /**
     * Parent order.
     */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(
            name = "order_id",
            nullable = false
    )
    private Order order;

    /**
     * Shop responsible for fulfillment.
     */
    @Column(nullable = false)
    private UUID shopId;

    /**
     * Shipment produced by this fulfillment group.
     */
    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "shipment_id")
    private Shipment shipment;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private FulfillmentStatus status;

    /**
     * Warehouse or branch identifier.
     * Optional if a shop has multiple fulfillment centers.
     */
    private UUID warehouseId;

    /**
     * Employee currently processing the order.
     */
    private UUID assignedStaffId;

    private LocalDateTime pickingStartedAt;

    private LocalDateTime packingStartedAt;

    private LocalDateTime readyForShipmentAt;

    private LocalDateTime completedAt;

    @Column(length = 1000)
    private String notes;

    @PrePersist
    public void prePersist() {

        if (status == null) {
            status = FulfillmentStatus.PENDING;
        }

    }

}