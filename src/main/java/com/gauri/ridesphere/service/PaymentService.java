package com.gauri.ridesphere.service;

import com.gauri.ridesphere.dto.PaymentRequest;
import com.gauri.ridesphere.dto.PaymentResponse;
import com.gauri.ridesphere.entity.Payment;
import com.gauri.ridesphere.entity.Ride;
import com.gauri.ridesphere.mapper.PaymentMapper;
import com.gauri.ridesphere.repository.PaymentRepository;
import com.gauri.ridesphere.repository.RideRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class PaymentService {

    private final PaymentRepository paymentRepository;
    private final RideRepository rideRepository;
    private final PaymentMapper paymentMapper;

    /**
     * Initiates a payment for a ride.
     * Creates a PENDING payment record.
     * In real app → call external gateway (Stripe/Razorpay) here.
     */
    @Transactional
    public PaymentResponse initiatePayment(Ride ride, PaymentRequest request) {
        if (ride.getStatus() != Ride.Status.ACCEPTED &&
                ride.getStatus() != Ride.Status.IN_PROGRESS) {
            throw new IllegalStateException(
                    "Cannot initiate payment for ride in status: " + ride.getStatus());
        }

        Payment payment = Payment.builder()
                .ride(ride)
                .amount(ride.getFare())
                .status(Payment.PaymentStatus.PENDING)
                .paymentMethod(request.getPaymentMethod())          // now uses the correct field
                .gatewayPaymentId("pi_" + UUID.randomUUID().toString().substring(0, 10)) // demo only
                .transactionRef(UUID.randomUUID().toString())
                .build();

        payment = paymentRepository.save(payment);

        // Optional: update ride status to reflect payment pending
        ride.setStatus(Ride.Status.IN_PROGRESS);
        rideRepository.save(ride);

        return paymentMapper.toResponse(payment);
    }

    /**
     * Confirms payment success (called after gateway callback or manual cash confirmation).
     * Updates status to SUCCEEDED and marks ride as COMPLETED.
     */
    @Transactional
    public PaymentResponse confirmPayment(Long rideId, String gatewayPaymentId) {
        Ride ride = rideRepository.findById(rideId)
                .orElseThrow(() -> new IllegalArgumentException("Ride not found with id: " + rideId));

        Payment payment = paymentRepository.findByRide(ride)
                .orElseThrow(() -> new IllegalStateException("No payment record found for this ride"));

        if (payment.getStatus() != Payment.PaymentStatus.PENDING) {
            throw new IllegalStateException("Payment is already in status: " + payment.getStatus());
        }

        // In real app: verify with gateway API (Stripe/Razorpay webhook or query)
        // Here we simulate success
        payment.setStatus(Payment.PaymentStatus.SUCCEEDED);
        payment.setGatewayPaymentId(gatewayPaymentId);

        payment = paymentRepository.save(payment);

        // Update ride to completed
        ride.setStatus(Ride.Status.COMPLETED);
        rideRepository.save(ride);

        return paymentMapper.toResponse(payment);
    }

    /**
     * Retrieves payment details for a specific ride.
     */
    @Transactional(readOnly = true)
    public PaymentResponse getPaymentForRide(Long rideId) {
        Ride ride = rideRepository.findById(rideId)
                .orElseThrow(() -> new IllegalArgumentException("Ride not found with id: " + rideId));

        Payment payment = paymentRepository.findByRide(ride)
                .orElseThrow(() -> new IllegalStateException("No payment found for this ride"));

        return paymentMapper.toResponse(payment);
    }

    /**
     * Optional: Mark payment as failed (manual or from gateway callback)
     */
    @Transactional
    public PaymentResponse markPaymentFailed(Long rideId, String reason) {
        Ride ride = rideRepository.findById(rideId)
                .orElseThrow(() -> new IllegalArgumentException("Ride not found"));

        Payment payment = paymentRepository.findByRide(ride)
                .orElseThrow(() -> new IllegalStateException("No payment found"));

        payment.setStatus(Payment.PaymentStatus.FAILED);
        // Optional: store failure reason in another field if you add one

        payment = paymentRepository.save(payment);

        // Optional: revert ride status or notify user
        // ride.setStatus(Ride.Status.PENDING); // or CANCELLED

        return paymentMapper.toResponse(payment);
    }


}