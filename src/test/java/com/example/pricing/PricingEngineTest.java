package com.example.pricing;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class PricingEngineTest {
    private final PricingEngine engine = new PricingEngine();

    @Test
    void regularCustomerWithoutDiscount_calculatesCorrectly() {
        PricingResult result = engine.calculate(
                List.of(new BigDecimal("10.00"), new BigDecimal("5.00")),
                List.of(2, 3),
                CustomerType.REGULAR,
                DiscountCode.NONE
        );

        assertEquals(new BigDecimal("35.00"), result.getSubtotal());
        assertEquals(new BigDecimal("0.00"), result.getDiscountAmount());
        assertEquals(new BigDecimal("2.80"), result.getTax());
        assertEquals(new BigDecimal("37.80"), result.getFinalPrice());
    }

    @Test
    void vipCustomerWithSave20_appliesBothDiscounts() {
        PricingResult result = engine.calculate(
                List.of(new BigDecimal("100.00")),
                List.of(1),
                CustomerType.VIP,
                DiscountCode.SAVE20
        );

        assertEquals(new BigDecimal("100.00"), result.getSubtotal());
        assertEquals(new BigDecimal("25.00"), result.getDiscountAmount());
        assertEquals(new BigDecimal("6.00"), result.getTax());
        assertEquals(new BigDecimal("81.00"), result.getFinalPrice());
    }

    @Test
    void mismatchBetweenPricesAndQuantities_throwsIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class, () -> engine.calculate(
                List.of(new BigDecimal("10.00")),
                List.of(1, 2),
                CustomerType.REGULAR,
                DiscountCode.NONE
        ));
    }
}
