package com.virendra.ai.security.controller;

import com.virendra.ai.security.dto.SecureOrderRequest;
import com.virendra.ai.security.dto.SecureOrderResponse;
import com.virendra.ai.security.service.SecureOrderService;

import jakarta.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import org.springframework.web.bind.annotation.*;

/**
 * Level 8.4: Secure Order Controller.
 *
 * API:
 * POST /api/security/order-status
 *
 * Demonstrates authorization checks
 * before returning order information.
 */
@RestController
@RequestMapping("/api/security")
public class SecureOrderController {

    /**
     * Inject order authorization service.
     */
    @Autowired
    private SecureOrderService secureOrderService;

    /**
     * Check order status with simulated ownership.
     *
     * @param request Customer and order IDs
     * @return Authorized or rejected response
     */
    @PostMapping("/order-status")
    public ResponseEntity<SecureOrderResponse> getStatus(
            @Valid @RequestBody SecureOrderRequest request) {

        /*
         * Execute ownership check.
         */
        SecureOrderResponse response =
                secureOrderService.getOrderStatus(request);

        /*
         * Return appropriate HTTP status.
         */
        if ("FORBIDDEN".equals(response.status())) {

            return ResponseEntity
                    .status(HttpStatus.FORBIDDEN)
                    .body(response);
        }

        if ("NOT_FOUND".equals(response.status())) {

            return ResponseEntity
                    .status(HttpStatus.NOT_FOUND)
                    .body(response);
        }

        return ResponseEntity.ok(response);
    }
}
