package com.portfolio.paymentsnetwork.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/payments")
public class PaymentController {
    @PostMapping("/route")
    public ResponseEntity<String> routePayment(@RequestBody String payload) {
        return ResponseEntity.ok("Payment routed and recorded");
    }
}
