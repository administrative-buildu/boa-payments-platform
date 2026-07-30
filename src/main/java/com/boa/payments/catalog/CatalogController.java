package com.boa.payments.catalog;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * TICKET (tpl_spec_search): returns the full catalog, unfiltered. Add search
 * on top of this — handle typos, no-results, and large catalogs gracefully.
 * Explain your approach and tradeoffs in your PR description.
 */
@RestController
@RequestMapping("/api")
public class CatalogController {

    public record Product(String id, String name, String category) {}

    private static final List<Product> CATALOG = List.of(
            new Product("p1", "Business Checking Account", "accounts"),
            new Product("p2", "Wire Transfer Service", "payments"),
            new Product("p3", "Merchant Card Reader", "devices"),
            new Product("p4", "Fraud Alert Subscription", "protection")
    );

    @GetMapping("/catalog/products")
    public List<Product> listProducts() {
        return CATALOG;
    }
}
