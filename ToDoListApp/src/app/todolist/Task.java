package app.todolist;

import java.io.Serializable;

public class Task implements Serializable {
    private static final long serialVersionUID = 1L;
    private String title;
    private String details;
    private boolean completed;

    public Task(String title, String details) {
        this.title = title;
        this.details = details;
        this.completed = false;
    }

    public String getTitle() { return title; }
    public String getDetails() { return details; }
    public boolean isCompleted() { return completed; }
    public void setCompleted(boolean c) { this.completed = c; }

    @Override
    public String toString() {
        return (completed ? "[x] " : "[ ] ") + title;
    }
}
