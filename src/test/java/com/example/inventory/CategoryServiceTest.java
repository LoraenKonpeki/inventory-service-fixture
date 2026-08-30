package com.example.inventory;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;

class CategoryServiceTest {
    @Test
    void emptyCategoryCanBeDeleted() {
        var service = new CategoryService(id -> {}, id -> 0, id -> 0);
        assertDoesNotThrow(() -> service.delete(7));
    }
}
