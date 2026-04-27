package com.example.pricing;

import java.math.BigDecimal;
import java.util.List;

public class BadPricingEngine {
    public static BigDecimal[] calculate(List<BigDecimal> prices, List<Integer> quantities, String customer, String coupon) {
        BigDecimal subtotal = BigDecimal.ZERO;
        for (int i = 0; i < prices.size(); i++) {
            subtotal = subtotal.add(prices.get(i).multiply(BigDecimal.valueOf(quantities.get(i))));
        }

        BigDecimal discount = BigDecimal.ZERO;
        if (coupon != null && coupon.equals("SAVE10")) {
            discount = subtotal.multiply(new BigDecimal("0.10"));
        } else if (coupon != null && coupon.equals("SAVE20")) {
            discount = subtotal.multiply(new BigDecimal("0.20"));
        }

        if (customer != null && customer.equals("VIP")) {
            if (discount.compareTo(BigDecimal.ZERO) == 0) {
                discount = subtotal.multiply(new BigDecimal("0.05"));
            } else {
                discount = discount.add(subtotal.multiply(new BigDecimal("0.05")));
            }
        }

        BigDecimal total = subtotal.subtract(discount).multiply(new BigDecimal("1.08"));

        return new BigDecimal[]{subtotal.setScale(2, BigDecimal.ROUND_HALF_UP), discount.setScale(2, BigDecimal.ROUND_HALF_UP), total.subtract(subtotal.subtract(discount)).setScale(2, BigDecimal.ROUND_HALF_UP), total.setScale(2, BigDecimal.ROUND_HALF_UP)};
    }
}
