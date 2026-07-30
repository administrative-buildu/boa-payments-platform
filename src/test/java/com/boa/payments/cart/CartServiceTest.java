package com.boa.payments.cart;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class CartServiceTest {

    private final CartService cartService = new CartService();

    @Test
    void singleQuantityItem() {
        var items = List.of(new CartService.CartItem("p1", new BigDecimal("10.00"), 1));
        assertEquals(new BigDecimal("10.00"), cartService.calculateTotal(items, null));
    }

    @Test
    void multipleQuantityItem() {
        // This currently FAILS against the starter code — that's the bug the
        // "total is sometimes wrong" ticket asks you to find and fix.
        var items = List.of(new CartService.CartItem("p1", new BigDecimal("10.00"), 3));
        assertEquals(new BigDecimal("30.00"), cartService.calculateTotal(items, null));
    }

    @Test
    void discountAppliedAfterQuantity() {
        var items = List.of(new CartService.CartItem("p1", new BigDecimal("10.00"), 2));
        assertEquals(new BigDecimal("18.00"), cartService.calculateTotal(items, "SAVE10"));
    }
}
