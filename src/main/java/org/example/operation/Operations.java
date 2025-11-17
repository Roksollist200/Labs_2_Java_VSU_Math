package org.example.operation;

import java.util.HashMap;

    /**
    * Класс для работы с арифметическими операциями по их приоритету
    */
public class Operations {
    /**
     * Возвращает список арифметических операий и их приоритеты
     *
     * @return HashMap с операторами, где ключ - символ операции, а значение ее приоритет
     */
    public static HashMap<String, Integer> getOperationsWithPriorities() {
        HashMap<String, Integer> operations = new HashMap<>();
        operations.put("+", 2);
        operations.put("-", 2);
        operations.put("*", 1);
        operations.put("/", 1);
        return operations;
    }
}
