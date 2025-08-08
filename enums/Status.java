package org.example.enums;

public enum Status {
    NEW("Новая задача"),
    IN_PROGRESS("В работе"),
    COMPLETED("Выполнено");


    private String value;

    public String getValue() {
        return value;
    }

    Status(String value) {
        this.value = value;
    }
}
