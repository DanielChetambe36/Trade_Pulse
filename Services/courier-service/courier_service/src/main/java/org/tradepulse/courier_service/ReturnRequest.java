package org.tradepulse.courier_service;

import jakarta.persistence.*;
import lombok.*;
import org.tradepulse.courier_service.enums.ReturnStatus;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "return_requests")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ReturnRequest extends BaseEntity {

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "shipment_id")
    private Shipment shipment;

    private UUID courierId;

    private UUID orderId;

    private UUID customerId;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private ReturnStatus status;

    @Column(length = 2000)
    private String reason;

    private String remarks;

    private LocalDateTime requestedAt;

    private LocalDateTime approvedAt;

    private LocalDateTime pickedUpAt;

    private LocalDateTime completedAt;

    private String returnTrackingNumber;
}
