package com.example.app;

import com.example.app.model.Item;
import com.example.app.service.ItemService;

public class Main {
    public static void main(String[] args) {
        ItemService service = new ItemService();

        try {
            service.addItem(new Item(1, "Laptop", 1200.00));
            service.addItem(new Item(2, "Keyboard", 85.50));

            System.out.println("Current Inventory:");
            service.getAllItems().forEach(System.out::println);
        } catch (Exception e) {
            System.err.println("Application error: " + e.getMessage());
        }
    }
}
