package com.gauri.ridesphere.entity;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;

/**
 * Entity representing a payment for a ride.
 * Supports multiple payment methods and integrates with gateways like Stripe/Razorpay.
 */
@Entity
@Table(name = "payments")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@ToString(exclude = {"ride"})  // prevent recursive toString with ride
public class Payment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "ride_id", nullable = false, unique = true)
    private Ride ride;

    @Column(nullable = false)
    private Double amount;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private PaymentStatus status = PaymentStatus.PENDING;

    /**
     * Payment method used (e.g., "CARD", "UPI", "WALLET", "CASH")
     */
    @Column(name = "payment_method", length = 50)
    private String paymentMethod;

    /**
     * Transaction ID/reference from the payment gateway (e.g., Stripe PaymentIntent ID)
     */
    @Column(name = "gateway_payment_id", length = 100)
    private String gatewayPaymentId;

    /**
     * Optional: reference for refunds or disputes
     */
    @Column(name = "transaction_ref", length = 100)
    private String transactionRef;

    @CreationTimestamp
    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    @PreUpdate
    public void preUpdate() {
        this.updatedAt = LocalDateTime.now();
    }

    public enum PaymentStatus {
        PENDING,
        PROCESSING,
        SUCCEEDED,
        FAILED,
        REFUNDED,
        CANCELLED
    }
}