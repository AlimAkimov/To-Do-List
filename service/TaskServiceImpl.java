package org.example.service;

import org.example.enums.Status;
import org.example.exceptions.TaskNotFoundException;
import org.example.model.Task;

import java.util.Collection;
import java.util.HashMap;

public class TaskServiceImpl implements TaskService {
    private HashMap<Integer, Task> tasks = new HashMap<>();
    private int taskId = 1;

    @Override
    public void addTask(String title, String description) {
        Task task = new Task(taskId, title, description, Status.NEW);
        tasks.put(taskId,task);
        taskId++;
        System.out.println("Задача добавлена: " + task);
    }

    @Override
    public void deleteTask(int id) {
        Task task = tasks.remove(id);
        if (task == null) {
            throw new TaskNotFoundException("Задача " + id + " не найдена");
        }
        System.out.println("Задача удалена: " + task);

    }

    @Override
    public void changeStatus(int id, Status status) {
        Task task = tasks.get(id);
        if (task == null) {
            throw new TaskNotFoundException("Задача " + id + " не найдена");
        }
        task.setStatus(status);
        System.out.println("Статус изменён: " + task);
    }

    @Override
    public Collection<Task> allTasks() {
        return tasks.values();
    }

    @Override
    public boolean taskExists(int id) {
        boolean containsed = tasks.containsKey(id);
        if (!containsed) {
            throw new TaskNotFoundException("Задача " + id + " не найдена");
        } else return containsed;
    }


}
