package com.coffeeshop.naive;

import java.io.FileWriter;
import java.io.IOException;

public class OrderLogger {
    private static final String LOG_FILE = "orders_log.txt";

    public void logTransaction(Order order, double finalPrice) {
        System.out.println("[System] Saving transaction logs to disk...");
        try (FileWriter writer = new FileWriter(LOG_FILE, true)) {
            writer.write("Customer: " + order.getCustomerName() + 
                         " | Item: " + order.getCoffeeType() + 
                         " | Total: " + finalPrice + "\n");
            System.out.println("[Database] Log successfully written to " + LOG_FILE);
        } catch (IOException e) {
            System.out.println("[CRITICAL ERROR] Failed to write to file system: " + e.getMessage());
        }
    }
}