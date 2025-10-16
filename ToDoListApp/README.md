# ToDoListApp (Swing + Serialization)

Simple Java Swing desktop To-Do list application. Tasks are saved using Java serialization to `tasks.ser`.

## Structure
- src/app/todolist/Task.java
- src/app/todolist/TaskStore.java
- src/app/todolist/TodoApp.java

## How to run
1. Compile:
   ```
   javac -d out src/app/todolist/*.java
   ```
2. Run:
   ```
   java -cp out app.todolist.TodoApp
   ```

## Features
- Add tasks
- Remove tasks
- Toggle complete/incomplete
- Auto-save on changes and on exit

## Notes
This uses Java Serialization for simplicity. For production you'd use a safer persistence (JSON, DB).
