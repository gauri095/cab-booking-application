// src/main/java/com/gauri/cabbookingapplication/dto/PaymentRequest.java
package com.gauri.ridesphere.dto;

import lombok.Data;

@Data
public class PaymentRequest {
    private String paymentMethod;   // "card", "upi", "cash", etc.
    private String paymentDetails;  // card token, upi id, etc. (depends on gateway)
}