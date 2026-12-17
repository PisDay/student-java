package edu.course.lab04;

import org.junit.jupiter.api.Test;

import java.util.HashMap;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

class MutableKeyExperimentTest {

    @Test
    void mutatingKeyAfterInsertBreaksLookup() {
        Map<MutableKey, String> map = new HashMap<>();
        MutableKey key = new MutableKey("alpha", 1);
        map.put(key, "значение");

        assertEquals("значение", map.get(key));

        key.setName("beta");

        assertNull(map.get(key),
                "После изменения ключа поиск по нему должен ломаться");

        assertEquals(1, map.size());
    }
}