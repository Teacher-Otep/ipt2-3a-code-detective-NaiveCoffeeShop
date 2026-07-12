package com.coffeeshop.naive;

public class OrderProcessor {
    private InvoiceCalculator calculator = new InvoiceCalculator();
    private ReceiptPrinter printer = new ReceiptPrinter();
    private OrderLogger logger = new OrderLogger();
    
    public void processOrder(String customerName, String coffeeType, double price) {
        Order order = new Order(customerName, coffeeType, price);
        
        double finalPrice = calculator.calculateFinalPrice(order.getBasePrice());
        printer.printReceipt(order, finalPrice);
        logger.logTransaction(order, finalPrice);
    }
}