package app.todolist;

import java.io.*;
import java.nio.file.*;
import java.util.ArrayList;
import java.util.List;

public class TaskStore {
    private Path file;

    public TaskStore(Path file) {
        this.file = file;
    }

    public void save(List<Task> tasks) {
        try (ObjectOutputStream oos = new ObjectOutputStream(Files.newOutputStream(file))) {
            oos.writeObject(new ArrayList<>(tasks));
        } catch (IOException e) {
            System.err.println("Failed to save tasks: " + e.getMessage());
        }
    }

    @SuppressWarnings("unchecked")
    public List<Task> load() {
        if (!Files.exists(file)) return new ArrayList<>();
        try (ObjectInputStream ois = new ObjectInputStream(Files.newInputStream(file))) {
            return (List<Task>) ois.readObject();
        } catch (Exception e) {
            System.err.println("Failed to load tasks: " + e.getMessage());
            return new ArrayList<>();
        }
    }
}
