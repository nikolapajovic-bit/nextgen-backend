package com.nextgen.model;

import com.nextgen.enumeration.PaymentMethod;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CheckoutRequest {
    private String shippingAddress;
    private PaymentMethod paymentMethod;
}
