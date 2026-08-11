package org.tradepulse.order_service;

import jakarta.persistence.*;
import lombok.*;
import org.tradepulse.order_service.OrderEventType;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "order_events")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class OrderEvent {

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
     * Type of event.
     */
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private OrderEventType eventType;

    /**
     * Human-readable description.
     */
    @Column(nullable =false, length = 500)
    private String description;

    /**
     * Service or component that generated the event.
     *
     * Examples:
     * ORDER_SERVICE
     * PAYMENT_SERVICE
     * INVENTORY_SERVICE
     * COURIER_SERVICE
     */
    @Column(nullable = false, length = 100)
    private String source;

    /**
     * Optional user, courier, or staff responsible.
     */
    private UUID actorId;

    /**
     * Optional related shipment.
     */
    private UUID shipmentId;

    /**
     * Optional fulfillment group.
     */
    private UUID fulfillmentGroupId;

    /**
     * Additional JSON metadata.
     */
    @Lob
    private String metadata;

    @Column(nullable = false)
    private LocalDateTime occurredAt;

    @PrePersist
    public void prePersist() {
        if (occurredAt == null) {
            occurredAt = LocalDateTime.now();
        }
    }

}
