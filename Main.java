package org.example;

import org.example.service.ConsoleTaskApp;
import org.example.service.TaskService;
import org.example.service.TaskServiceImpl;

public class Main {
    public static void main(String[] args) {
        TaskService taskService = new TaskServiceImpl();
        ConsoleTaskApp taskApp = new ConsoleTaskApp(taskService);

        //После запуска будет доступно 2 пункта меню. Если добавить хотя бы одну задачу - появятся остальные пункты
        taskApp.run();

    }
        }


