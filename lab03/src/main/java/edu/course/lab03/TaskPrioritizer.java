package edu.course.lab03;

public class TaskPrioritizer {
    private final PriorityPolicy policy;

    public TaskPrioritizer(PriorityPolicy policy) {
        if (policy == null) throw new IllegalArgumentException("policy == null");
        this.policy = policy;
    }

    /** Возвращает задачу с более высоким приоритетом (или a при равенстве). */
    public ProjectTask selectMorePriority(ProjectTask a, ProjectTask b) {
        int pa = policy.calculatePriority(a);
        int pb = policy.calculatePriority(b);
        return pa >= pb ? a : b;
    }
}