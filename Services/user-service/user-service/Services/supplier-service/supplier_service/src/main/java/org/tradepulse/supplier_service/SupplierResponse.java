package org.tradepulse.supplier_service;

import lombok.*;
import org.tradepulse.supplier_service.Supplier;

import java.time.Instant;
import java.util.UUID;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SupplierResponse {

    private UUID id;

    private UUID userId;

    private String businessName;

    private String registrationNumber;

    private String businessType;

    private String description;

    private String phone;

    private String email;

    private String website;

    private String logoUrl;

    private Supplier.SupplierStatus status;

    private Supplier.SupplierVerificationStatus verificationStatus;

    private Double rating;

    private Long totalOrders;

    private Instant createdAt;

    private Instant updatedAt;
}