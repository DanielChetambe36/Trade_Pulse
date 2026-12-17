package org.tradepulse.courier_service;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.util.UUID;

@Entity
@Table(name = "shipping_rates")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ShippingRate extends BaseEntity {
    @Id
    private UUID id;

    @Column(nullable = false)
    private String name;

    private String region;

    private Double minimumDistanceKm;

    private Double maximumDistanceKm;

    private Double maximumWeightKg;

    @Column(nullable = false)
    private BigDecimal basePrice;

    private BigDecimal pricePerKm;

    private BigDecimal pricePerKg;

    private Boolean active;
    private BigDecimal expressMultiplier;

    private BigDecimal fragileMultiplier;

    private BigDecimal oversizedMultiplier;
}
