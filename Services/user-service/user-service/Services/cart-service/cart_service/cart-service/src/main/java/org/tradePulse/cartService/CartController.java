package org.tradePulse.cartService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.tradePulse.cartService.AddCartItemRequest;
import org.tradePulse.cartService.ApplyCouponRequest;
import org.tradePulse.cartService.MergeGuestCartRequest;
import org.tradePulse.cartService.UpdateCartItemRequest;
import org.tradePulse.cartService.CartDTO;
import org.tradePulse.cartService.CartValidationDTO;
import org.tradePulse.cartService.ShippingEstimateDTO;
import org.tradePulse.cartService.CartService;

import java.util.UUID;

@RestController
@RequestMapping("/cart")
@RequiredArgsConstructor
public class CartController {

    private final CartService cartService;

    /*
    |--------------------------------------------------------------------------
    | Get Cart
    |--------------------------------------------------------------------------
    */

    @GetMapping
    public ResponseEntity<CartDTO> getCart() {

        return ResponseEntity.ok(
                cartService.getCart()
        );

    }

    /*
    |--------------------------------------------------------------------------
    | Save Entire Cart
    |--------------------------------------------------------------------------
    | Optional
    | You can remove this endpoint if you decide not to support replacing
    | the entire cart.
    */

    @PutMapping
    public ResponseEntity<CartDTO> saveCart() {

        return ResponseEntity.ok(
                cartService.getCart()
        );

    }

    /*
    |--------------------------------------------------------------------------
    | Add Item
    |--------------------------------------------------------------------------
    */

    @PostMapping("/items")
    public ResponseEntity<CartDTO> addItem(
            @Valid
            @RequestBody
            AddCartItemRequest request
    ) {

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(
                        cartService.addItem(request)
                );

    }

    /*
    |--------------------------------------------------------------------------
    | Update Quantity
    |--------------------------------------------------------------------------
    */

    @PutMapping("/items/{cartItemId}")
    public ResponseEntity<CartDTO> updateItem(

            @PathVariable
            UUID cartItemId,

            @Valid
            @RequestBody
            UpdateCartItemRequest request

    ) {

        return ResponseEntity.ok(

                cartService.updateItem(
                        cartItemId,
                        request
                )

        );

    }

    /*
    |--------------------------------------------------------------------------
    | Remove Item
    |--------------------------------------------------------------------------
    */

    @DeleteMapping("/items/{cartItemId}")
    public ResponseEntity<CartDTO> removeItem(

            @PathVariable
            UUID cartItemId

    ) {

        return ResponseEntity.ok(

                cartService.removeItem(
                        cartItemId
                )

        );

    }

    /*
    |--------------------------------------------------------------------------
    | Clear Cart
    |--------------------------------------------------------------------------
    */

    @DeleteMapping
    public ResponseEntity<Void> clearCart() {

        cartService.clearCart();

        return ResponseEntity.noContent().build();

    }

    /*
    |--------------------------------------------------------------------------
    | Apply Coupon
    |--------------------------------------------------------------------------
    */

    @PostMapping("/coupon")
    public ResponseEntity<CartDTO> applyCoupon(

            @Valid
            @RequestBody
            ApplyCouponRequest request

    ) {

        return ResponseEntity.ok(

                cartService.applyCoupon(request)

        );

    }

    /*
    |--------------------------------------------------------------------------
    | Validate Inventory
    |--------------------------------------------------------------------------
    */

    @GetMapping("/validate")
    public ResponseEntity<CartValidationDTO> validateCart() {

        return ResponseEntity.ok(

                cartService.validateCart()

        );

    }

    /*
    |--------------------------------------------------------------------------
    | Estimate Shipping
    |--------------------------------------------------------------------------
    */

    @GetMapping("/shipping/{addressId}")
    public ResponseEntity<ShippingEstimateDTO> estimateShipping(

            @PathVariable
            UUID addressId

    ) {

        return ResponseEntity.ok(

                cartService.estimateShipping(
                        addressId
                )

        );

    }

    /*
    |--------------------------------------------------------------------------
    | Merge Guest Cart
    |--------------------------------------------------------------------------
    */

    @PostMapping("/merge")
    public ResponseEntity<CartDTO> mergeGuestCart(

            @Valid
            @RequestBody
            MergeGuestCartRequest request

    ) {

        return ResponseEntity.ok(

                cartService.mergeGuestCart(request)

        );

    }

}
