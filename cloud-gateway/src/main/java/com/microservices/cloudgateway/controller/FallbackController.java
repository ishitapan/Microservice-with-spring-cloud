package com.microservices.cloudgateway.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class FallbackController {

    @GetMapping("/payment-fallback")
    public ResponseEntity<String> orderFallback() {
        return ResponseEntity.ok("ORDER-SERVICE is currently unavailable. Please try again later.");
    }
}