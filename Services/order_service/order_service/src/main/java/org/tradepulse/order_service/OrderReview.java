package org.tradepulse.order_service;

import jakarta.persistence.*;
import lombok.*;
import org.tradepulse.order_service.ReviewStatus;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(
        name = "order_reviews",
        uniqueConstraints = {
                @UniqueConstraint(
                        columnNames = {
                                "order_id",
                                "customer_id"
                        }
                )
        }
)
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class OrderReview {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    /**
     * Reviewed order.
     */
    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(
            name = "order_id",
            nullable = false
    )
    private Order order;

    /**
     * Customer who submitted the review.
     */
    @Column(nullable = false)
    private UUID customerId;

    /**
     * Shop being reviewed.
     */
    @Column(nullable = false)
    private UUID shopId;

    /**
     * Courier involved.
     */
    private UUID courierId;

    /**
     * Overall order experience.
     */
    @Column(nullable = false)
    private Integer overallRating;

    /**
     * Delivery experience.
     */
    private Integer deliveryRating;

    /**
     * Packaging quality.
     */
    private Integer packagingRating;

    /**
     * Courier experience.
     */
    private Integer courierRating;

    /**
     * Customer comments.
     */
    @Column(length = 2000)
    private String comment;

    /**
     * Future image attachments.
     */
    @Lob
    private String attachments;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private ReviewStatus status;

    @Column(nullable = false)
    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;

    @PrePersist
    public void prePersist() {

        if (createdAt == null) {
            createdAt = LocalDateTime.now();
        }

        if (status == null) {
            status = ReviewStatus.PENDING;
        }

    }

    @PreUpdate
    public void preUpdate() {
        updatedAt = LocalDateTime.now();
    }

}
