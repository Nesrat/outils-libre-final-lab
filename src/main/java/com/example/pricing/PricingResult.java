package com.example.pricing;

import java.math.BigDecimal;

public final class PricingResult {
    private final BigDecimal subtotal;
    private final BigDecimal discountAmount;
    private final BigDecimal tax;
    private final BigDecimal finalPrice;

    public PricingResult(BigDecimal subtotal, BigDecimal discountAmount, BigDecimal tax, BigDecimal finalPrice) {
        this.subtotal = subtotal;
        this.discountAmount = discountAmount;
        this.tax = tax;
        this.finalPrice = finalPrice;
    }

    public BigDecimal getSubtotal() {
        return subtotal;
    }

    public BigDecimal getDiscountAmount() {
        return discountAmount;
    }

    public BigDecimal getTax() {
        return tax;
    }

    public BigDecimal getFinalPrice() {
        return finalPrice;
    }
}
