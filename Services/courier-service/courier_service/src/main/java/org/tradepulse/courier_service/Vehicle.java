package org.tradepulse.courier_service;

import jakarta.persistence.*;
import lombok.*;
import org.tradepulse.courier_service.enums.VehicleType;

import java.time.LocalDate;
import java.util.UUID;

@Entity
@Table(name = "vehicles")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Vehicle extends BaseEntity {
    private UUID courierId;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "courier_id")
    private Courier courier;

    @Enumerated(EnumType.STRING)
    private VehicleType type;

    @Column(nullable = false, unique = true)
    private String registrationNumber;

    private String make;

    private String model;

    private Integer manufactureYear;

    private Integer capacityKg;

    private Boolean active;
    private LocalDate insuranceExpiry;

    private LocalDate inspectionExpiry;

    private String color;

    private String vinNumber;
}