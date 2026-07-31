package com.boa.payments.auth;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import java.util.Map;

/**
 * Login endpoint.
 *
 * TICKET (tpl_spec_ratelimit): this endpoint currently has NO protection
 * against repeated failed attempts — that's exactly the gap the
 * rate-limiting ticket asks you to close. Add rate limiting (e.g. lock out
 * or slow down after N failed attempts per email/IP within a time window),
 * and explain your approach, edge cases, and tradeoffs in your PR
 * description.
 */
@RestController
@RequestMapping("/api")
public class LoginController {

    // Toy in-memory user store for this exercise — never do this in real production.
    private static final Map<String, String> USERS = Map.of(
            "demo@boa.com", "demo-password-123"
    );

    public record LoginRequest(String email, String password) {}

    @PostMapping("/login")
    public Map<String, String> login(@RequestBody LoginRequest req) {
        String stored = USERS.get(req.email());
        if (stored == null || !stored.equals(req.password())) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "invalid credentials");
        }
        return Map.of("status", "ok", "email", req.email());
    }
}
