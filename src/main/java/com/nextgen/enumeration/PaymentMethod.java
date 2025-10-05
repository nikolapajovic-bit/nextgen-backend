package com.nextgen.enumeration;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

public enum PaymentMethod {
    CASH_ON_DELIVERY("cash_on_delivery"),
    CREDIT_CARD("credit_card");

    private final String value;

    PaymentMethod(String value) {
        this.value = value;
    }

    @JsonValue
    public String getValue() {
        return value;
    }

    @JsonCreator
    public static PaymentMethod fromString(String text) {
        for (PaymentMethod pm : PaymentMethod.values()) {
            if (pm.value.equalsIgnoreCase(text)) {
                return pm;
            }
        }
        throw new IllegalArgumentException("Unvalid payment method: " + text);
    }
}
