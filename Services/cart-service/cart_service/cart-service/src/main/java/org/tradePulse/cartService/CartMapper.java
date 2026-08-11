package org.tradePulse.cartService;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;
import org.tradePulse.cartService.CartDTO;
import org.tradePulse.cartService.CartItemDTO;
import org.tradePulse.cartService.Cart;
import org.tradePulse.cartService.CartItem;

import java.util.List;

@Mapper(
        componentModel = "spring"
)
public interface CartMapper {

    /*
    |--------------------------------------------------------------------------
    | Cart
    |--------------------------------------------------------------------------
    */

    @Mapping(
            target = "couponCode",
            source = "coupon.code"
    )
    @Mapping(
            target = "totalItems",
            source = "items",
            qualifiedByName = "calculateTotalItems"
    )
    CartDTO toCartDTO(Cart cart);

    List<CartDTO> toCartDTOList(List<Cart> carts);

    /*
    |--------------------------------------------------------------------------
    | Cart Items
    |--------------------------------------------------------------------------
    */

    CartItemDTO toCartItemDTO(CartItem cartItem);

    List<CartItemDTO> toCartItemDTOList(List<CartItem> cartItems);

    /*
    |--------------------------------------------------------------------------
    | Helpers
    |--------------------------------------------------------------------------
    */

    @Named("calculateTotalItems")
    default Integer calculateTotalItems(List<CartItem> items) {

        if (items == null || items.isEmpty()) {

            return 0;

        }

        return items.stream()
                .mapToInt(CartItem::getQuantity)
                .sum();

    }

}