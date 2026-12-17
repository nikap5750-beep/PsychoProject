package com.nika.psychoproject.models;


public class Task {
    private int taskId;
    private String taskName;
    private String description;
    private String date;
    private boolean completed;

    public Task(int taskId, String taskName,
                String description, String date) {
        this.taskId = taskId;
        this.taskName = taskName;
        this.description = description;
        this.date = date;
        this.completed = false;
    }

    public Task() {
    }

    public int getTaskId() { return taskId; }
    public String getTaskName() { return taskName; }
    public String getDescription() { return description; }
    public String getDate() { return date; }
    public boolean isCompleted() { return completed; }

    public void setCompleted(boolean completed) {
        this.completed = completed;
    }


    public void setTaskId(int taskId) {
        this.taskId = taskId;
    }

    public void setTaskName(String taskName) {
        this.taskName = taskName;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setDate(String date) {
        this.date = date;
    }

    @Override
    public String toString() {
        return "Task{" +
                "taskId=" + taskId +
                ", taskName='" + taskName + '\'' +
                ", description='" + description + '\'' +
                ", date='" + date + '\'' +
                ", completed=" + completed +
                '}';
    }
}
