package org.tradepulse.courier_service;

import jakarta.persistence.*;
import lombok.*;
import org.tradepulse.courier_service.enums.AvailabilityStatus;
import org.tradepulse.courier_service.enums.CourierStatus;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "couriers")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Courier extends BaseEntity {

    @Column(nullable = false)
    private UUID userId;

    @Column(nullable = false)
    private String companyName;

    @Column(nullable = false)
    private String contactPerson;

    @Column(nullable = false, unique = true)
    private String email;

    private String phoneNumber;

    private String logoUrl;

    @Column(length = 2000)
    private String description;

    @Enumerated(EnumType.STRING)
    private CourierStatus status;

    @Enumerated(EnumType.STRING)
    private AvailabilityStatus availability;

    private Boolean verified;

    private Double averageRating;

    private Integer totalDeliveries;

    private BigDecimal walletBalance;

    private Double currentLatitude;

    private Double currentLongitude;

    @OneToMany(mappedBy = "courier", cascade = CascadeType.ALL)
    @Builder.Default
    private List<Vehicle> vehicles = new ArrayList<>();

    @OneToMany(mappedBy = "courier", cascade = CascadeType.ALL)
    @Builder.Default
    private List<Driver> drivers = new ArrayList<>();

    @OneToMany(mappedBy = "courier", cascade = CascadeType.ALL)
    @Builder.Default
    private List<Shipment> shipments = new ArrayList<>();

    @OneToMany(mappedBy = "courier", cascade = CascadeType.ALL)
    @Builder.Default
    private List<CoverageArea> coverageAreas = new ArrayList<>();
}
