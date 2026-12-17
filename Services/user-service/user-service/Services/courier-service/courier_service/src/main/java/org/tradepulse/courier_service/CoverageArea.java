package org.tradepulse.courier_service;

import jakarta.persistence.*;
import lombok.*;

import java.util.UUID;

@Entity
@Table(name = "coverage_areas")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CoverageArea extends BaseEntity {
    @Id
    private UUID id;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "courier_id")
    private Courier courier;

    @Column(nullable = false)
    private String county;

    private String town;

    private String zone;

    private String postalCode;

    private Boolean active;

    private Double minimumDeliveryRadiusKm;

    private Double maximumDeliveryRadiusKm;

    private Boolean supportsExpressDelivery;

    private Boolean supportsSameDayDelivery;
}
