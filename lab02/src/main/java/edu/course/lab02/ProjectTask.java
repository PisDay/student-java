package edu.course.lab02;

public final class ProjectTask {
    private final String id;
    private final String title;
    private TaskStatus status;
    private int estimatedHours;

    public ProjectTask(String id, String title, int estimatedHours) {
        if (id == null || id.isBlank()) throw new IllegalArgumentException("id");
        if (title == null || title.isBlank()) throw new IllegalArgumentException("title");
        if (estimatedHours <= 0) throw new IllegalArgumentException("hours");
        this.id = id;
        this.title = title;
        this.estimatedHours = estimatedHours;
        this.status = TaskStatus.NEW;
    }

    public void changeStatus(TaskStatus newStatus) {
        if (newStatus == null) throw new IllegalArgumentException("status");
        this.status = newStatus;
    }

    public void increaseEstimate(int extraHours) {
        if (extraHours <= 0) throw new IllegalArgumentException("extraHours");
        this.estimatedHours += extraHours;
    }

    public boolean isCompleted() { return status == TaskStatus.DONE; }

    public String getId()          { return id; }
    public String getTitle()       { return title; }
    public TaskStatus getStatus()  { return status; }
    public int getEstimatedHours() { return estimatedHours; }
}