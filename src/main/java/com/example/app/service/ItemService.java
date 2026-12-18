package com.example.app.service;

import com.example.app.model.Item;
import com.example.app.util.AppException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ItemService {
    private final List<Item> items = new ArrayList<>();

    public void addItem(Item item) {
        if (item == null || item.name() == null || item.name().isBlank()) {
            throw new AppException("Item name cannot be empty.");
        }
        items.add(item);
    }

    public List<Item> getAllItems() {
        return Collections.unmodifiableList(items);
    }
}
