package edu.course.lab02;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ProjectTaskTest {

    @Test
    void createsValidTask() {
        ProjectTask t = new ProjectTask("T-1", "Реализовать API", 8);
        assertEquals("T-1", t.getId());
        assertEquals(TaskStatus.NEW, t.getStatus());
        assertFalse(t.isCompleted());
    }

    @Test
    void blankIdRejected() {
        assertThrows(IllegalArgumentException.class,
            () -> new ProjectTask("  ", "t", 1));
    }

    @Test
    void nullTitleRejected() {
        assertThrows(IllegalArgumentException.class,
            () -> new ProjectTask("id", null, 1));
    }

    @Test
    void nonPositiveEstimateRejected() {
        assertThrows(IllegalArgumentException.class,
            () -> new ProjectTask("id", "t", 0));
    }

    @Test
    void changeStatusToDoneMarksCompleted() {
        ProjectTask t = new ProjectTask("id", "t", 2);
        t.changeStatus(TaskStatus.DONE);
        assertTrue(t.isCompleted());
    }

    @Test
    void increaseEstimateByPositive() {
        ProjectTask t = new ProjectTask("id", "t", 2);
        t.increaseEstimate(3);
        assertEquals(5, t.getEstimatedHours());
    }

    @Test
    void increaseEstimateByNegativeRejected() {
        ProjectTask t = new ProjectTask("id", "t", 2);
        assertThrows(IllegalArgumentException.class, () -> t.increaseEstimate(-1));
        assertEquals(2, t.getEstimatedHours());
    }
}