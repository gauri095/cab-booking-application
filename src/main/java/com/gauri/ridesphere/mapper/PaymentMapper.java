package com.gauri.ridesphere.mapper;

import com.gauri.ridesphere.dto.PaymentResponse;
import com.gauri.ridesphere.entity.Payment;
import com.gauri.ridesphere.dto.PaymentResponse;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface PaymentMapper {

    @Mapping(target = "paymentId", source = "id")
    @Mapping(target = "rideId", source = "ride.id")
    @Mapping(target = "amount", source = "amount")
    @Mapping(target = "status", source = "status")
    @Mapping(target = "paymentMethod", source = "paymentMethod")
    @Mapping(target = "gatewayPaymentId", source = "gatewayPaymentId")
    @Mapping(target = "transactionRef", source = "transactionRef")
    @Mapping(target = "createdAt", source = "createdAt")
    @Mapping(target = "updatedAt", source = "updatedAt")
    // Optional ride summary (flattening)
    @Mapping(target = "rideStatus", source = "ride.status")
    @Mapping(target = "pickupLocation", source = "ride.pickupLocation")
    @Mapping(target = "dropLocation", source = "ride.dropLocation")
    PaymentResponse toResponse(Payment payment);
}