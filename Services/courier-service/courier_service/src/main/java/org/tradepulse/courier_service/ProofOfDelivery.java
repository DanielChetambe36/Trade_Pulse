package org.tradepulse.courier_service;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "proof_of_delivery")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ProofOfDelivery extends BaseEntity {
    @Id
    private UUID id;
    @OneToOne
    @JoinColumn(name = "delivery_id", nullable = false)
    private Delivery delivery;

    private String recipientName;

    private String recipientPhone;

    private String photoUrl;

    private String signatureUrl;

    private Boolean otpVerified;

    private String otpCode;

    private LocalDateTime deliveredAt;

    private Double latitude;

    private Double longitude;
}
