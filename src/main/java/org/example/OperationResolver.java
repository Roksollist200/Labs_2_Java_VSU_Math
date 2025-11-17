package org.example;

import java.io.IOException;

import org.example.library.Calculatable;
import org.example.library.MutableInteger;
import org.example.operation.Operation;
import org.example.operation.Operations;
import org.example.operation.impl.DivOperation;
import org.example.operation.impl.MinusOperation;
import org.example.operation.impl.MulOperation;
import org.example.operation.impl.PlusOperation;

    /**
     * Класс для преобразования строки в постфиксной форме в дерево операций для вычисления
    */
public class OperationResolver {
    /**
     * Преобразует выражение постфиксное выражение в дерево операций
     *
     * @param expression строка с выражением в RPN формате
     * @return Calculatable<Double> для получения результата
     */
    public Calculatable<Double> resolve(String expression) {
        // делим по пробелам
        String[] parts = expression.split("\\s+");

        int index = 0;
        MutableInteger lastIndex = new MutableInteger(parts.length - 1);

        return getCalculatable(parts, lastIndex);
    }

    Calculatable<Double> getCalculatable(String[] parts, MutableInteger index) {
        if (index.get() < 0) {
            return null;
        } else {
            String current = parts[index.get()];
            if (current == null) {
                return null;
            }

            if (isNum(current)) {
                return new Operand(current);
            }
            if (isOperation(current)) {
                index.decrement();
                Calculatable<Double> rightPart = getCalculatable(parts, index);
                if (rightPart == null) {
                    return null;
                }

                index.decrement();
                Calculatable<Double> leftPart = getCalculatable(parts, index);
                if (leftPart == null) {
                    return null;
                }
                switch (current) {
                    case "+":
                        return new PlusOperation(leftPart, rightPart);
                    case "-":
                        return new MinusOperation(leftPart, rightPart);
                    case "*":
                        return new MulOperation(leftPart, rightPart);
                    case "/":
                        return new DivOperation(leftPart, rightPart);
                    default:
                        break;
                }
            }
        }
        return null;
    }

    private boolean isNum(String part) {
        try {
            Double.parseDouble(part);
        } catch (NumberFormatException error) {
            return false;
        }
        return true;
    }

    private boolean isOperation(String part) {
        return Operations.getOperationsWithPriorities().keySet().contains(part);
    }
}
