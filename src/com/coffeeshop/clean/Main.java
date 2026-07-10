package com.coffeeshop.clean;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== Starting Clean, SOLID-Compliant System ===");
        
        OrderProcessor processor = new OrderProcessor();
        
        // Create an immutable data object representing the customer's request
        Order order = new Order("Juan Dela Cruz", "Caramel Macchiato", 150.0);
        
        // Execute cleanly
        processor.processOrder(order);
    }
}