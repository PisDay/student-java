package edu.course.lab04;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class SampleIdTest {

    @Test
    void equalIdsHaveEqualHashCodes() {
        SampleId a = new SampleId("iris", 1);
        SampleId b = new SampleId("iris", 1);

        assertEquals(a, b);
        assertEquals(a.hashCode(), b.hashCode()); 
    }

    @Test
    void differentDatasetOrNumberAreNotEqual() {
        SampleId a = new SampleId("iris", 1);
        SampleId b = new SampleId("iris", 2);
        SampleId c = new SampleId("wine", 1);

        assertNotEquals(a, b);
        assertNotEquals(a, c);
    }

    @Test
    void equalsWithNullOrOtherTypeIsFalse() {
        SampleId a = new SampleId("iris", 1);
        assertFalse(a.equals(null));
        assertFalse(a.equals("iris-1"));
        assertFalse(a.equals(42));
    }

    @Test
    void reflexiveAndSymmetric() {
        SampleId a = new SampleId("iris", 1);
        SampleId b = new SampleId("iris", 1);

        assertTrue(a.equals(a));   
        assertTrue(a.equals(b));
        assertTrue(b.equals(a));   
    }
}