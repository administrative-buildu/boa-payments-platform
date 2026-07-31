package com.boa.payments.cart;

import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;
import java.util.Map;

/**
 * TICKET (tpl_bug_cart): "total is sometimes wrong" — there's a real bug in
 * calculateTotal below. Find the root cause, fix it, and explain your fix +
 * how you verified it in your PR description. See CartServiceTest for a
 * test that currently fails against this starter code.
 */
@Service
public class CartService {

    private static final Map<String, BigDecimal> DISCOUNT_CODES = Map.of(
            "SAVE10", new BigDecimal("0.10"),
            "SAVE20", new BigDecimal("0.20")
    );

    public record CartItem(String sku, BigDecimal price, int quantity) {}

    public BigDecimal calculateTotal(List<CartItem> items, String discountCode) {
        BigDecimal subtotal = items.stream()
                .map(CartItem::price)                    // bug: ignores item.quantity()
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        BigDecimal discount = discountCode == null ? null : DISCOUNT_CODES.get(discountCode);
        if (discount != null) {
            subtotal = subtotal.subtract(subtotal.multiply(discount));
        }
        return subtotal.setScale(2, RoundingMode.HALF_UP);
    }
}
