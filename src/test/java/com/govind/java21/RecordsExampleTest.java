package com.govind.java21;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class RecordsExampleTest {
    @Test
    void createsDeveloperRecord() {
        var developer = new RecordsExample.Developer("Govind", "Java Backend Developer");

        assertEquals("Govind", developer.name());
        assertEquals("Java Backend Developer", developer.role());
    }

    @Test
    void rejectsBlankName() {
        assertThrows(IllegalArgumentException.class,
                () -> new RecordsExample.Developer(" ", "Developer"));
    }
}
