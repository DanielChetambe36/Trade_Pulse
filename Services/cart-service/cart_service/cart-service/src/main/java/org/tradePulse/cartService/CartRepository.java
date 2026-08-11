package org.tradePulse.cartService;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.tradePulse.cartService.Cart;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface CartRepository extends JpaRepository<Cart, UUID> {

    /**
     * Logged-in user's active cart.
     */
    Optional<Cart> findByUserIdAndCheckedOutFalseAndActiveTrue(UUID userId);

    /**
     * Guest user's active cart.
     */
    Optional<Cart> findByGuestTokenAndCheckedOutFalseAndActiveTrue(String guestToken);

    /**
     * Find by user.
     */
    Optional<Cart> findByUserId(UUID userId);

    /**
     * Find by guest token.
     */
    Optional<Cart> findByGuestToken(String guestToken);

    /**
     * Exists.
     */
    boolean existsByUserId(UUID userId);

    /**
     * Delete guest cart.
     */
    void deleteByGuestToken(String guestToken);

}
