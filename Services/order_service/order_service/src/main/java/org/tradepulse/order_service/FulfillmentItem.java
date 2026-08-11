package org.tradepulse.order_service;

import jakarta.persistence.*;
import lombok.*;

import java.util.UUID;

@Entity
@Table(name = "fulfillment_items")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class FulfillmentItem {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    /**
     * Parent fulfillment group.
     */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(
            name = "fulfillment_group_id",
            nullable = false
    )
    private FulfillmentGroup fulfillmentGroup;

    /**
     * Original order item.
     */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(
            name = "order_item_id",
            nullable = false
    )
    private OrderItem orderItem;

    /**
     * Quantity requested.
     */
    @Column(nullable = false)
    private Integer requestedQuantity;

    /**
     * Quantity successfully picked.
     */
    @Column(nullable = false)
    @Builder.Default
    private Integer fulfilledQuantity = 0;

    /**
     * Quantity unavailable.
     */
    @Column(nullable = false)
    @Builder.Default
    private Integer rejectedQuantity = 0;

    /**
     * Optional reason if items couldn't be fulfilled.
     */
    @Column(length = 500)
    private String rejectionReason;
}
