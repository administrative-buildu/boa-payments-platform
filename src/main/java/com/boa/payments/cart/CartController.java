package com.boa.payments.cart;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class CartController {

    private final CartService cartService;

    public CartController(CartService cartService) {
        this.cartService = cartService;
    }

    public record CartRequest(List<CartService.CartItem> items, String discountCode) {}

    @PostMapping("/cart/total")
    public Map<String, BigDecimal> total(@RequestBody CartRequest req) {
        return Map.of("total", cartService.calculateTotal(req.items(), req.discountCode()));
    }
}
