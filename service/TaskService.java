package org.example.service;

import org.example.enums.Status;
import org.example.model.Task;

import java.util.Collection;

public interface TaskService {
    void addTask(String title, String description);

    void deleteTask(int id);

    void changeStatus(int id, Status status);

    Collection<Task> allTasks();

    boolean taskExists(int id);
}
