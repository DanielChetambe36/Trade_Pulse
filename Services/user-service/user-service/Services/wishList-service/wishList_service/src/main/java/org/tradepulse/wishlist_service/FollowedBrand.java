package org.tradepulse.wishlist_service;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(
        name = "followed_brands",
        uniqueConstraints = {
                @UniqueConstraint(columnNames = {"user_id", "brand_id"})
        }
)
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class FollowedBrand {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(nullable = false)
    private UUID userId;

    @Column(nullable = false)
    private UUID brandId;

    private LocalDateTime followedAt;

    @PrePersist
    void created() {
        followedAt = LocalDateTime.now();
    }
}
