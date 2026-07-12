package com.coffeeshop.naive;

public class InvoiceCalculator {
    private static final double LOCAL_TAX_RATE = 0.12;

    public double calculateFinalPrice(double basePrice) {
        return basePrice + (basePrice * LOCAL_TAX_RATE);
    }
}