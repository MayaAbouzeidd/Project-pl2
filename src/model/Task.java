package model;

public class Task {

    private int taskId;
    private String title;
    private String description;
    private String status;
    private String priority;
    private String assignedEmployee;

    public Task() {
    }

    public Task(int taskId, String title, String description,
                String status, String priority, String assignedEmployee) {
        this.taskId = taskId;
        this.title = title;
        this.description = description;
        this.status = status;
        this.priority = priority;
        this.assignedEmployee = assignedEmployee;
    }

    public int getTaskId() { return taskId; }
    public void setTaskId(int taskId) { if (taskId > 0) this.taskId = taskId; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public String getPriority() { return priority; }
    public void setPriority(String priority) { this.priority = priority; }

    public String getAssignedEmployee() { return assignedEmployee; }
    public void setAssignedEmployee(String assignedEmployee) { this.assignedEmployee = assignedEmployee; }

    public String displayTask() {
        return "Task ID: " + taskId
                + ", Title: " + title
                + ", Status: " + status
                + ", Priority: " + priority
                + ", Employee: " + assignedEmployee;
    }
}