package com.example.pricing;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;

public class PricingEngine {
    private static final BigDecimal TAX_RATE = new BigDecimal("0.08");
    private static final BigDecimal VIP_RATE = new BigDecimal("0.05");

    public PricingResult calculate(List<BigDecimal> prices, List<Integer> quantities, CustomerType customerType, DiscountCode discountCode) {
        validateInputs(prices, quantities);

        BigDecimal subtotal = calculateSubtotal(prices, quantities);
        BigDecimal discountAmount = calculateDiscount(subtotal, customerType, discountCode);
        BigDecimal tax = calculateTax(subtotal.subtract(discountAmount));
        BigDecimal finalPrice = subtotal.subtract(discountAmount).add(tax).setScale(2, RoundingMode.HALF_UP);

        return new PricingResult(subtotal, discountAmount, tax, finalPrice);
    }

    private void validateInputs(List<BigDecimal> prices, List<Integer> quantities) {
        if (prices == null || quantities == null) {
            throw new IllegalArgumentException("Prices and quantities must not be null");
        }
        if (prices.size() != quantities.size()) {
            throw new IllegalArgumentException("Prices and quantities must have the same length");
        }
    }

    private BigDecimal calculateSubtotal(List<BigDecimal> prices, List<Integer> quantities) {
        BigDecimal subtotal = BigDecimal.ZERO;
        for (int i = 0; i < prices.size(); i++) {
            subtotal = subtotal.add(prices.get(i).multiply(BigDecimal.valueOf(quantities.get(i))));
        }
        return subtotal.setScale(2, RoundingMode.HALF_UP);
    }

    private BigDecimal calculateDiscount(BigDecimal subtotal, CustomerType customerType, DiscountCode discountCode) {
        if (subtotal.compareTo(BigDecimal.ZERO) <= 0) {
            return BigDecimal.ZERO.setScale(2, RoundingMode.HALF_UP);
        }

        BigDecimal discount = discountCode.getRate().multiply(subtotal);
        if (customerType == CustomerType.VIP) {
            discount = discount.add(subtotal.multiply(VIP_RATE));
        }

        return discount.setScale(2, RoundingMode.HALF_UP);
    }

    private BigDecimal calculateTax(BigDecimal taxableAmount) {
        return taxableAmount.multiply(TAX_RATE).setScale(2, RoundingMode.HALF_UP);
    }
}
