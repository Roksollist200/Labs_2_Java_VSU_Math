package org.example;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.List;
import java.util.Stack;

import org.example.operation.Operations;;

    /**
    * Преобразователь строки с выражением в постфиксную форму (Revers Polish Notation)
    */
public class RpnTransformer {
    /**
     * Преобразует математическое выражение из инфиксной записи в постфиксную,
     * при этом удаляет пробелы и обрабатывает операторы по приоритетам
     *
     * @param expression математическое выражение в инфиксной записи
     * @return выражение в постфиксной записи RPN
     */
    public String transform(String expression) {

        HashMap<String, Integer> operations = Operations.getOperationsWithPriorities();
        Set<String> allOperations = new HashSet<>(operations.keySet());
        String leftBracket = "(";
        String rightBracket = ")";

        allOperations.add(leftBracket);
        allOperations.add(rightBracket);

        String cleanExpression = cleanExpression(expression);

        List<String> result = new ArrayList<>();
        Stack<String> operationStack = new Stack<>();

        int index = 0;
        boolean shouldRunNext = true;

        while (shouldRunNext) {
            int nextOperationIndex = cleanExpression.length();
            String nextOperation = "";
            // Поиск следующего оператора или скобки
            for (String operation : allOperations) {
                int i = cleanExpression.indexOf(operation, index);
                if (i >= 0 && i < nextOperationIndex) {
                    nextOperation = operation;
                    nextOperationIndex = i;
                }
            }

            // Оператор не найден
            if (nextOperationIndex == cleanExpression.length()) {
                shouldRunNext = false;
            } else {
                // Если оператору или скобке предшествует операнд, добавляем его в выходную строку
                if (index != nextOperationIndex) {
                    result.add(cleanExpression.substring(index, nextOperationIndex));
                }
                // Обработка операторов и скобок
                // Открывающая скобка
                if (nextOperation.equals(leftBracket)) {
                    processLeftBracket(operationStack, nextOperation);
                }
                // Закрывающая скобка
                else if (nextOperation.equals(rightBracket)) {
                    processRightBracket(operationStack, result, leftBracket);
                }
                // Операция
                else {
                    processOperation(operationStack, result, leftBracket, operations, nextOperation);
                }
                index = nextOperationIndex + nextOperation.length();
            }
        }

        // Добавление в выходную строку операндов после последнего операнда
        if (index != cleanExpression.length()) {
            result.add(cleanExpression.substring(index));
        }
        // Пробразование выходного списка к выходной строке
        while (!operationStack.empty()) {
            result.add(operationStack.pop());
        }
        return result.stream()
                .reduce((a, b) -> a + " " + b)
                .orElse("");
    }

    String cleanExpression(String expression) {
        return expression.replaceAll(" ", "");
    }

    private void processLeftBracket(
            Stack<String> operationStack,
            String operation
    ) {
        operationStack.push(operation);
    }

    private void processRightBracket(
            Stack<String> operationStack,
            List<String> result,
            String leftBracket
    ) {
        while (!operationStack.peek().equals(leftBracket)) {
            result.add(operationStack.pop());
            if (operationStack.isEmpty()) {
                throw new ArrayIndexOutOfBoundsException("Скобки не сбалансированы");
            }
        }
        operationStack.pop();
    }

    private void processOperation(
            Stack<String> operationStack,
            List<String> result,
            String leftBracket,
            Map<String, Integer> operations,
            String operation
    ) {
        while (!operationStack.isEmpty() && !operationStack.peek().equals(leftBracket) &&
                operations.get(operation) >= operations.get(operationStack.peek())
        ) {
            result.add(operationStack.pop());
        }
        operationStack.push(operation);
    }
}
