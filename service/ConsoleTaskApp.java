package org.example.service;

import org.example.enums.Status;
import org.example.exceptions.TaskNotFoundException;
import org.example.model.Task;

import java.util.Collection;
import java.util.Map;
import java.util.Scanner;

public class ConsoleTaskApp {
    private final Scanner scan;
    private final TaskService taskService;
    private static final Map<String, Status> STATUS_MAP = Map.of(
            "1", Status.NEW,
            "2", Status.IN_PROGRESS,
            "3", Status.COMPLETED
    );

    public ConsoleTaskApp(TaskService taskService) {
        this.scan = new Scanner(System.in);
        this.taskService = taskService;
    }

    private Integer getValidTaskId() {
        while (true) {
            System.out.print("Введите ID задачи (0 - отмена): ");
            String input = scan.nextLine().trim();
            if (input.equals("0")) {
                return null;
            }
            try {
                int id = Integer.parseInt(input);
                if (taskService.taskExists(id)) {
                    return id;
                }
            } catch (NumberFormatException e) {
                System.out.println("Ошибка: введите число");
            } catch (TaskNotFoundException e) {
                System.out.println("Ошибка: " + e.getMessage());
            }
        }
    }

    private Status getValidStatus() {
        while (true) {
            System.out.print("Выберите статус (1-Новая, 2-В работе, 3-Завершена. 0-выход в меню): ");
            String choice = scan.nextLine().trim();
            if (choice.equals("0")) {
                return null;
            }
            Status status = STATUS_MAP.get(choice);
            if (status != null) {
                return status;
            }
            System.out.println("Ошибка: допустимые значения - 1, 2, 3 или 0");
        }
    }

    private void addTask() {
        System.out.print("Введите название: ");
        String title = scan.nextLine().trim();
        System.out.print("Введите описание: ");
        String description = scan.nextLine().trim();
        taskService.addTask(title, description);
    }

    private void deleteTask() {
        Integer id = getValidTaskId();
        if (id == null) {
            return;
        }
        try {
            taskService.deleteTask(id);
        } catch (TaskNotFoundException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }

    private void changeStatus() {
        Integer id = getValidTaskId();
        if (id == null) {
            return;
        }
        Status status = getValidStatus();
        if (status == null) {
            return;
        }
        try {
            taskService.changeStatus(id, status);
        } catch (TaskNotFoundException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }

    private void showTasks() {
        Collection<Task> tasks = taskService.allTasks();
        if (tasks.isEmpty()) {
            System.out.println("Список задач пуст!");
        } else {
            System.out.println(tasks);
        }
    }

    private boolean checkTasksExist() {
        if (taskService.allTasks().isEmpty()) {
            System.out.println("Сделайте выбор из доступных пунктов!");
            return false;
        }
        return true;
    }

    public void run() {
        while (true) {
            System.out.println("Меню:");
            System.out.println("1. Добавить задачу");
            if (!taskService.allTasks().isEmpty()) {
                System.out.println("2. Удалить задачу");
                System.out.println("3. Изменить статус");
                System.out.println("4. Показать все задачи");
            }
            System.out.println("5. Выключить программу");
            System.out.print("Выберите действие: ");

            String choice = scan.nextLine().trim();
            try {
                switch (choice) {
                    case "1" -> addTask();
                    case "2" -> {
                        if (checkTasksExist()) {
                            deleteTask();
                        }
                    }
                    case "3" -> {
                        if (checkTasksExist()) {
                            changeStatus();
                        }
                    }
                    case "4" -> {
                        if (checkTasksExist()) {
                            showTasks();
                        }
                    }
                    case "5" -> {
                        System.out.println("Выход из программы");
                        return;
                    }
                    default -> System.out.println("Неверный выбор");
                }
            } catch (Exception e) {
                System.out.println("Ошибка: " + e.getMessage());
            }
        }
    }
}
