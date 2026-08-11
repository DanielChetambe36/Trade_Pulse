package org.tradePulse.cartService;

import org.tradePulse.cartService.AddCartItemRequest;
import org.tradePulse.cartService.ApplyCouponRequest;
import org.tradePulse.cartService.MergeGuestCartRequest;
import org.tradePulse.cartService.UpdateCartItemRequest;
import org.tradePulse.cartService.CartDTO;
import org.tradePulse.cartService.CartValidationDTO;
import org.tradePulse.cartService.ShippingEstimateDTO;

import java.util.UUID;

public interface CartService {

    CartDTO getCart();

    CartDTO addItem(AddCartItemRequest request);

    CartDTO updateItem(
            UUID cartItemId,
            UpdateCartItemRequest request
    );

    CartDTO removeItem(UUID cartItemId);

    void clearCart();

    CartDTO applyCoupon(
            ApplyCouponRequest request
    );

    CartValidationDTO validateCart();

    ShippingEstimateDTO estimateShipping(
            UUID addressId
    );

    CartDTO mergeGuestCart(
            MergeGuestCartRequest request
    );

}
