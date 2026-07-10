package com.coffeeshop.clean;

public class PricingService {
    private static final double VAT_RATE = 0.12; // 12% Local Tax

    public double calculateFinalPrice(Order order) {
        return order.getBasePrice() * (1 + VAT_RATE);
    }
}