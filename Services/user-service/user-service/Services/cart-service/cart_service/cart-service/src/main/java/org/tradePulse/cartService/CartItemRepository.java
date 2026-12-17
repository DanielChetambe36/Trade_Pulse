package org.tradePulse.cartService;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.tradePulse.cartService.CartItem;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface CartItemRepository extends JpaRepository<CartItem, UUID> {

    /**
     * All items in a cart.
     */
    List<CartItem> findByCartId(UUID cartId);

    /**
     * Specific item in cart.
     */
    Optional<CartItem> findByIdAndCartId(
            UUID id,
            UUID cartId
    );

    /**
     * Product already exists?
     */
    Optional<CartItem> findByCartIdAndProductIdAndShopId(
            UUID cartId,
            UUID productId,
            UUID shopId
    );

    /**
     * Delete every item.
     */
    void deleteByCartId(UUID cartId);

    /**
     * Count.
     */
    long countByCartId(UUID cartId);

}
