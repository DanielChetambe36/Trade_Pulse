package org.tradePulse.cartService;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.tradePulse.cartService.Cart;
import org.tradePulse.cartService.CartItem;
import org.tradePulse.cartService.Coupon;
import org.tradePulse.cartService.DiscountType;

import java.math.BigDecimal;
import java.math.RoundingMode;

@Service
@RequiredArgsConstructor
public class CartCalculationServiceImpl
        implements CartCalculationService {

    @Override
    public void calculate(Cart cart) {

        calculateSubtotal(cart);

        calculateDiscount(cart);

        calculateTax(cart);

        calculateGrandTotal(cart);

    }

    /*
    |--------------------------------------------------------------------------
    | Private Helpers
    |--------------------------------------------------------------------------
    */

    private void calculateSubtotal(Cart cart) {

        BigDecimal subtotal = cart.getItems()
                .stream()
                .map(CartItem::getSubtotal)
                .reduce(
                        BigDecimal.ZERO,
                        BigDecimal::add
                );

        cart.setSubtotal(subtotal);

    }

    private void calculateDiscount(Cart cart) {

        Coupon coupon = cart.getCoupon();

        if (coupon == null || !Boolean.TRUE.equals(coupon.getValid())) {

            cart.setDiscount(BigDecimal.ZERO);

            return;

        }

        BigDecimal subtotal = cart.getSubtotal();

        BigDecimal discount = BigDecimal.ZERO;

        switch (coupon.getDiscountType()) {

            case FIXED ->

                    discount = coupon.getDiscountValue();

            case PERCENTAGE ->

                    discount = subtotal.multiply(
                            coupon.getDiscountValue()
                                    .divide(
                                            BigDecimal.valueOf(100),
                                            2,
                                            RoundingMode.HALF_UP
                                    )
                    );

            case FREE_SHIPPING ->

                    discount = BigDecimal.ZERO;

        }

        if (discount.compareTo(subtotal) > 0) {

            discount = subtotal;

        }

        coupon.setAppliedDiscount(discount);

        cart.setDiscount(discount);

    }

    private void calculateTax(Cart cart) {

        BigDecimal taxableAmount =
                cart.getSubtotal()
                        .subtract(cart.getDiscount());

        BigDecimal tax = taxableAmount.multiply(
                BigDecimal.valueOf(0.16)
        );

        cart.setTax(
                tax.setScale(
                        2,
                        RoundingMode.HALF_UP
                )
        );

    }

    private void calculateGrandTotal(Cart cart) {

        BigDecimal total =
                cart.getSubtotal()
                        .subtract(cart.getDiscount())
                        .add(cart.getShippingCost())
                        .add(cart.getTax());

        cart.setTotal(total);

    }

}
