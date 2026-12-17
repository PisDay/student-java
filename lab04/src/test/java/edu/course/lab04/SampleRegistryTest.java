package edu.course.lab04;

import org.junit.jupiter.api.Test;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

class SampleRegistryTest {

    private DataSample sample(String id, double v) {
        return new DataSample(id, "class-A", v);
    }

    @Test
    void basicOperations() {
        SampleRegistry registry = new SampleRegistry();
        SampleId id = new SampleId("iris", 1);
        DataSample s1 = sample("s1", 1.5);

        assertTrue(registry.isEmpty(), "новый реестр должен быть пустым");
        assertEquals(0, registry.size(), "размер нового реестра должен быть 0");
        assertFalse(registry.containsKey(id), "ключ ещё не добавлен");

        assertNull(registry.put(id, s1), "первое добавление возвращает null");
        assertEquals(1, registry.size(), "после добавления размер 1");
        assertTrue(registry.containsKey(id), "ключ должен присутствовать");
        assertEquals(Optional.of(s1), registry.get(id), "значение должно находиться по ключу");

        assertEquals(s1, registry.remove(id), "remove возвращает удалённое значение");
        assertEquals(0, registry.size(), "после удаления размер 0");
        assertFalse(registry.containsKey(id), "удалённого ключа быть не должно");
        assertEquals(Optional.empty(), registry.get(id), "после удаления get возвращает empty");
    }

    @Test
    void equalButDifferentKeyInstancesFindSameValue() {
        SampleRegistry registry = new SampleRegistry();
        DataSample s1 = sample("s1", 1.5);

        SampleId key1 = new SampleId("iris", 1);
        SampleId key2 = new SampleId("iris", 1);

        registry.put(key1, s1);

        assertEquals(Optional.of(s1), registry.get(key2),
                "поиск по логически равному ключу должен находить значение");
        assertTrue(registry.containsKey(key2),
                "containsKey по логически равному ключу должен быть true");
        assertEquals(1, registry.size(),
                "вставка через другой экземпляр того же ключа не увеличивает размер");
    }

    @Test
    void reAddingWithEqualKeyReplacesValueAndDoesNotIncreaseSize() {
        SampleRegistry registry = new SampleRegistry();
        SampleId key1 = new SampleId("iris", 1);
        SampleId key2 = new SampleId("iris", 1);
        DataSample s1 = sample("s1", 1.5);
        DataSample s2 = sample("s2", 2.5);

        registry.put(key1, s1);
        DataSample previous = registry.put(key2, s2);

        assertEquals(s1, previous, "повторное добавление возвращает старое значение");
        assertEquals(1, registry.size(), "размер не должен увеличиваться при замене");
        assertEquals(Optional.of(s2), registry.get(key1),
                "значение должно быть заменено на новое");
    }

    @Test
    void collisionKeysWithSameHashCodeKeepDifferentValues() {
        SampleId a = new SampleId("a", 31);
        SampleId b = new SampleId("b", 0);

        assertEquals(a.hashCode(), b.hashCode(),
                "ключи должны иметь одинаковый hashCode");
        assertNotEquals(a, b,
                "ключи с одинаковым hashCode должны быть логически неравными");

        SampleRegistry registry = new SampleRegistry();
        DataSample s1 = sample("s1", 1.0);
        DataSample s2 = sample("s2", 2.0);
        registry.put(a, s1);
        registry.put(b, s2);

        assertEquals(2, registry.size(),
                "коллизия не должна склеивать разные ключи");
        assertEquals(Optional.of(s1), registry.get(a),
                "значение по первому ключу должно сохраниться");
        assertEquals(Optional.of(s2), registry.get(b),
                "значение по второму ключу должно сохраниться");
    }

    @Test
    void getReturnsEmptyForAbsentKey() {
        SampleRegistry registry = new SampleRegistry();
        assertEquals(Optional.empty(), registry.get(new SampleId("missing", 99)),
                "для отсутствующего ключа get возвращает empty");
    }
}