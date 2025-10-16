package app.todolist;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.nio.file.Paths;
import java.util.List;
import java.util.ArrayList;

public class TodoApp {
    private DefaultListModel<Task> model = new DefaultListModel<>();
    private JList<Task> list = new JList<>(model);
    private TaskStore store = new TaskStore(Paths.get("tasks.ser"));

    public TodoApp() {
        loadTasks();
        JFrame frame = new JFrame("To-Do List App");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(500, 400);

        JPanel top = new JPanel(new BorderLayout());
        JTextField titleField = new JTextField();
        top.add(titleField, BorderLayout.CENTER);
        JButton addBtn = new JButton("Add Task");
        top.add(addBtn, BorderLayout.EAST);

        addBtn.addActionListener(e -> {
            String t = titleField.getText().trim();
            if (!t.isEmpty()) {
                Task task = new Task(t, "");
                model.addElement(task);
                titleField.setText(""); 
                saveTasks();
            }
        });

        list.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        JScrollPane sp = new JScrollPane(list);

        JPanel controls = new JPanel();
        JButton removeBtn = new JButton("Remove");
        JButton toggleBtn = new JButton("Toggle Complete");
        controls.add(removeBtn);
        controls.add(toggleBtn);

        removeBtn.addActionListener(e -> {
            int i = list.getSelectedIndex();
            if (i >= 0) { model.remove(i); saveTasks(); }
        });

        toggleBtn.addActionListener(e -> {
            int i = list.getSelectedIndex();
            if (i >= 0) {
                Task t = model.get(i);
                t.setCompleted(!t.isCompleted());
                model.set(i, t); // refresh
                saveTasks();
            }
        });

        frame.getContentPane().add(top, BorderLayout.NORTH);
        frame.getContentPane().add(sp, BorderLayout.CENTER);
        frame.getContentPane().add(controls, BorderLayout.SOUTH);

        frame.addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) { saveTasks(); }
        });

        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    private void loadTasks() {
        List<Task> tasks = store.load();
        tasks.forEach(model::addElement);
    }

    private void saveTasks() {
        List<Task> tasks = new ArrayList<>();
        for (int i = 0; i < model.size(); i++) tasks.add(model.get(i));
        store.save(tasks);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(TodoApp::new);
    }
}
