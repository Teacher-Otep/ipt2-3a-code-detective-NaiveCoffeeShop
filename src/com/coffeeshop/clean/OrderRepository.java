package com.coffeeshop.clean;

import java.io.FileWriter;
import java.io.IOException;

public class OrderRepository {
    private static final String LOG_FILE = "clean_orders_log.txt";

    public void saveToFile(Order order, double finalPrice) {
        try (FileWriter writer = new FileWriter(LOG_FILE, true)) {
            writer.write("Customer: " + order.getCustomerName() + 
                         " | Item: " + order.getCoffeeType() + 
                         " | Total: " + finalPrice + "\n");
            System.out.println("[Data Storage] Log successfully saved via OrderRepository.");
        } catch (IOException e) {
            System.out.println("[ERROR] Storage failed: " + e.getMessage());
        }
    }
}