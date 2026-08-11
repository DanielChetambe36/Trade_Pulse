package org.tradePulse.cartService;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "guest_carts")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class GuestCart {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    /**
     * Anonymous visitor token.
     * Generated when the guest first creates a cart.
     */
    @Column(nullable = false, unique = true)
    private String guestToken;

    /**
     * Guest's active cart.
     */
    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "cart_id", nullable = false)
    private Cart cart;

    /**
     * Guest cart expiration.
     */
    @Column(nullable = false)
    private LocalDateTime expiresAt;

    @Column(nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @PrePersist
    public void onCreate() {

        createdAt = LocalDateTime.now();

        if (expiresAt == null) {

            // Guest carts expire after 30 days.
            expiresAt = createdAt.plusDays(30);

        }

    }

    /**
     * Convenience helper.
     */
    public boolean isExpired() {

        return LocalDateTime.now().isAfter(expiresAt);

    }

}
