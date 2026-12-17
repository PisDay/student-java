package edu.course.lab03;

public class ProjectTask {
    private final String title;
    private final int effort;     // трудоёмкость, напр. в часах
    private final String status;  // "NEW", "IN_PROGRESS", "DONE"

    public ProjectTask(String title, int effort, String status) {
        this.title = title;
        this.effort = effort;
        this.status = status;
    }

    public String getTitle() { return title; }
    public int getEffort()   { return effort; }
    public String getStatus(){ return status; }
}