package org.tradePulse.cartService;

import lombok.RequiredArgsConstructor;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.tradePulse.cartService.ProductResponse;
import org.tradePulse.cartService.AddCartItemRequest;
import org.tradePulse.cartService.ApplyCouponRequest;
import org.tradePulse.cartService.MergeGuestCartRequest;
import org.tradePulse.cartService.UpdateCartItemRequest;
import org.tradePulse.cartService.CartDTO;
import org.tradePulse.cartService.CartValidationDTO;
import org.tradePulse.cartService.ShippingEstimateDTO;
import org.tradePulse.cartService.Cart;
import org.tradePulse.cartService.CartItem;
import org.tradePulse.cartService.CartMapper;
import org.tradePulse.cartService.CartItemRepository;
import org.tradePulse.cartService.CartRepository;

import java.util.UUID;

@Service
@RequiredArgsConstructor
@Transactional
public class CartServiceImpl implements CartService {

    private final CartRepository cartRepository;
    private final CartItemRepository cartItemRepository;

    private final CartMapper cartMapper;

    private final ProductIntegrationService productIntegrationService;
    private final InventoryIntegrationService inventoryIntegrationService;
    private final PromotionIntegrationService promotionIntegrationService;
    private final ShippingIntegrationService shippingIntegrationService;

    private final CartCalculationService cartCalculationService;

    @Override
    public CartDTO getCart() {

        Cart cart = getOrCreateCart();

        return cartMapper.toCartDTO(cart);

    }

    @Override
    public CartDTO addItem(AddCartItemRequest request) {

        Cart cart = getOrCreateCart();

        ProductResponse product =
                productIntegrationService.getProduct(
                        request.getProductId()
                );

        inventoryIntegrationService.validateAvailability(
                request.getProductId(),
                request.getQuantity()
        );

        CartItem item = cartItemRepository
                .findByCartIdAndProductIdAndShopId(
                        cart.getId(),
                        request.getProductId(),
                        request.getShopId()
                )
                .orElse(null);

        if (item == null) {

            item = CartItem.builder()
                    .cart(cart)
                    .productId(product.getId())
                    .shopId(product.getShopId())
                    .sellerId(product.getSellerId())
                    .productName(product.getName())
                    .sku(product.getSku())
                    .imageUrl(product.getImageUrl())
                    .variant(request.getVariant())
                    .unitPrice(product.getPrice())
                    .quantity(request.getQuantity())
                    .build();

            item.calculateSubtotal();

            cart.getItems().add(item);

        } else {

            item.setQuantity(
                    item.getQuantity() +
                            request.getQuantity()
            );

            item.calculateSubtotal();

        }

        cartCalculationService.calculate(cart);

        cartRepository.save(cart);

        return cartMapper.toCartDTO(cart);

    }

    @Override
    public CartDTO updateItem(
            UUID cartItemId,
            UpdateCartItemRequest request
    ) {

        Cart cart = getOrCreateCart();

        CartItem item = cartItemRepository
                .findById(cartItemId)
                .orElseThrow(CartItemNotFoundException::new);

        if (!item.getCart().getId().equals(cart.getId())) {

            throw new UnauthorizedCartAccessException();

        }

        inventoryIntegrationService.validateAvailability(
                item.getProductId(),
                request.getQuantity()
        );

        item.setQuantity(request.getQuantity());

        item.calculateSubtotal();

        cartCalculationService.calculate(cart);

        cartRepository.save(cart);

        return cartMapper.toCartDTO(cart);

    }

    @Override
    public CartDTO removeItem(UUID cartItemId) {

        Cart cart = getOrCreateCart();

        CartItem item = cartItemRepository
                .findById(cartItemId)
                .orElseThrow(CartItemNotFoundException::new);

        if (!item.getCart().getId().equals(cart.getId())) {

            throw new UnauthorizedCartAccessException();

        }

        cart.getItems().remove(item);

        cartItemRepository.delete(item);

        cartCalculationService.calculate(cart);

        cartRepository.save(cart);

        return cartMapper.toCartDTO(cart);

    }

    @Override
    public void clearCart() {

        Cart cart = getOrCreateCart();

        cart.getItems().clear();

        cart.setCoupon(null);

        cartCalculationService.calculate(cart);

        cartRepository.save(cart);

    }

    @Override
    public CartDTO applyCoupon(
            ApplyCouponRequest request
    ) {

        Cart cart = getOrCreateCart();

        Coupon coupon =
                promotionIntegrationService.validateCoupon(
                        request.getCouponCode(),
                        cart
                );

        cart.setCoupon(coupon);

        cartCalculationService.calculate(cart);

        cartRepository.save(cart);

        return cartMapper.toCartDTO(cart);

    }

    @Override
    public CartValidationDTO validateCart() {

        Cart cart = getOrCreateCart();

        return inventoryIntegrationService.validateCart(cart);

    }

    @Override
    public ShippingEstimateDTO estimateShipping(
            UUID addressId
    ) {

        Cart cart = getOrCreateCart();

        return shippingIntegrationService
                .estimateShipping(
                        cart,
                        addressId
                );

    }

    @Override
    public CartDTO mergeGuestCart(
            MergeGuestCartRequest request
    ) {

        Cart cart = getOrCreateCart();

        request.getItems()
                .forEach(item -> {

                    // reuse addItem logic
                    addItem(item);

                });

        return cartMapper.toCartDTO(cart);

    }



    /*
    |--------------------------------------------------------------------------
    | Helpers
    |--------------------------------------------------------------------------
    */

    private Cart getOrCreateCart() {

        UUID userId = getCurrentUserId();

        return cartRepository
                .findByUserIdAndCheckedOutFalseAndActiveTrue(
                        userId
                )
                .orElseGet(() -> {

                    Cart cart = Cart.builder()
                            .userId(userId)
                            .build();

                    return cartRepository.save(cart);

                });

    }

    /**
     * Placeholder.
     * We'll replace this once JWT is finished.
     */
    private UUID getCurrentUserId() {

        String userId =
                SecurityContextHolder
                        .getContext()
                        .getAuthentication()
                        .getName();

        return UUID.fromString(userId);

    }

}