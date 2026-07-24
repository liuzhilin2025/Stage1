package com.practice.project.taskManager;

public class Task {
    protected String id;
    protected String title;
    protected String description;
    protected String priority;
    protected String status;
    protected String deadline;
    protected String createdAt;

    public Task(String id, String title, String description, String priority, String status, String deadline, String createdAt) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.priority = priority;
        this.status = status;
        this.deadline = deadline;
        this.createdAt = createdAt;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getPriority() {
        return priority;
    }

    public void setPriority(String priority) {
        this.priority = priority;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getDeadline() {
        return deadline;
    }

    public void setDeadline(String deadline) {
        this.deadline = deadline;
    }

    public String getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(String createdAt) {
        this.createdAt = createdAt;
    }

    @Override
    public String toString() {
        return "Task{" +
                "id='" + id + '|' +
                " title='" + title + '|' +
                " description='" + description + '|' +
                " priority='" + priority + '|' +
                " status='" + status + '|' +
                " deadline='" + deadline + '|' +
                " createdAt='" + createdAt + '|' +
                '}';
    }
}
