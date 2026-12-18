package com.example.app.service;

import com.example.app.model.Item;
import com.example.app.util.AppException;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ItemServiceTest {

    @Test
    void shouldAddValidItem() {
        ItemService service = new ItemService();
        service.addItem(new Item(1, "Mouse", 25.00));

        assertEquals(1, service.getAllItems().size());
        //assertEquals("Mouse", service.getAllItems().get(0).name()); // Java 17
        assertEquals("Mouse", service.getAllItems().getFirst().name()); // Java 21
    }

    @Test
    void shouldRejectBlankName() {
        ItemService service = new ItemService();
        assertThrows(AppException.class, () -> service.addItem(new Item(2, "  ", 10.00)));
    }
}
