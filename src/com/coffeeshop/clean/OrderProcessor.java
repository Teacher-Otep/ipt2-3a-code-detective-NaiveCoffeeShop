package com.coffeeshop.clean;

public class OrderProcessor {
    private final PricingService pricingService = new PricingService();
    private final ReceiptPrinter receiptPrinter = new ReceiptPrinter();
    private final OrderRepository orderRepository = new OrderRepository();

    public void processOrder(Order order) {
        System.out.println("[System] Orchestrating clean order processing...");
        
        // 1. Calculate price via specialized service
        double finalPrice = pricingService.calculateFinalPrice(order);
        
        // 2. Delegate presentation to printer
        receiptPrinter.printConsoleReceipt(order, finalPrice);
        
        // 3. Delegate data storage to repository
        orderRepository.saveToFile(order, finalPrice);
    }
}