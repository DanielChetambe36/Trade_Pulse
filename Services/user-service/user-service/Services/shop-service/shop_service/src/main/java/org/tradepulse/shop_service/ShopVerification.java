package org.tradepulse.shop_service;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "shop_verifications")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ShopVerification {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * One verification record belongs to one shop.
     */
    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "shop_id", nullable = false, unique = true)
    private Shop shop;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    @Builder.Default
    private VerificationStatus status = VerificationStatus.PENDING;

    /**
     * Business registration number supplied by the owner.
     */
    @Column(nullable = false)
    private String businessRegistrationNumber;

    @OneToMany(
            mappedBy = "verification",
            cascade = CascadeType.ALL,
            orphanRemoval = true
    )
    @Builder.Default
    private List<ShopDocument> documents = new ArrayList<>();

    /**
     * Tax PIN.
     */
    @Column(nullable = false)
    private String taxPin;

    /**
     * National ID / Passport of owner.
     */
    private String ownerIdentificationNumber;

    /**
     * Administrator who approved/rejected verification.
     */
    private Long reviewedBy;

    /**
     * Admin remarks.
     */
    @Column(length = 1000)
    private String reviewComments;

    /**
     * Date submitted.
     */
    private LocalDateTime submittedAt;

    /**
     * Date reviewed.
     */
    private LocalDateTime reviewedAt;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;

    @PrePersist
    public void onCreate() {

        createdAt = LocalDateTime.now();
        updatedAt = createdAt;

        if (submittedAt == null) {
            submittedAt = LocalDateTime.now();
        }
    }

    @PreUpdate
    public void onUpdate() {
        updatedAt = LocalDateTime.now();
    }
}