package com.example.pricing;

import java.math.BigDecimal;
import java.util.Arrays;
import java.util.Optional;

public enum DiscountCode {
    NONE(BigDecimal.ZERO),
    SAVE10(new BigDecimal("0.10")),
    SAVE20(new BigDecimal("0.20"));

    private final BigDecimal rate;

    DiscountCode(BigDecimal rate) {
        this.rate = rate;
    }

    public BigDecimal getRate() {
        return rate;
    }

    public static DiscountCode from(String code) {
        if (code == null || code.isBlank()) {
            return NONE;
        }

        Optional<DiscountCode> match = Arrays.stream(values())
                .filter(value -> value.name().equalsIgnoreCase(code.trim()))
                .findFirst();

        return match.orElse(NONE);
    }
}
