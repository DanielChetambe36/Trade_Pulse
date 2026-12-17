package org.tradepulse.wishlist_service;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(
        name = "followed_shops",
        uniqueConstraints = {
                @UniqueConstraint(columnNames = {"user_id", "shop_id"})
        }
)
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class FollowedShop {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(nullable = false)
    private UUID userId;

    @Column(nullable = false)
    private UUID shopId;

    private LocalDateTime followedAt;

    @PrePersist
    void created() {
        followedAt = LocalDateTime.now();
    }
}
