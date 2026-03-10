package com.gauri.ridesphere.dto;

import com.gauri.ridesphere.entity.Payment;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * Response DTO for payment-related API endpoints.
 * Returned when querying or confirming payment status.
 * Includes essential details for frontend display without exposing internal data.
 */
@Data
public class PaymentResponse {

    private Long paymentId;
    private Long rideId;
    private Double amount;
    private Payment.PaymentStatus status;

    /**
     * Payment method used (e.g., "CARD", "UPI", "CASH")
     */
    private String paymentMethod;

    /**
     * Gateway-specific transaction ID (e.g., Stripe PaymentIntent ID)
     */
    private String gatewayPaymentId;

    /**
     * Internal transaction reference (useful for refunds/tracking)
     */
    private String transactionRef;

    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    // Optional flattened ride info for easier frontend usage
    private String rideStatus;
    private String pickupLocation;
    private String dropLocation;

    // Optional: Add more ride/driver summary if needed
    // private String riderName;
    // private String driverName;
}