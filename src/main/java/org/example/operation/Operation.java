package org.example.operation;

import org.example.library.Calculatable;

    /**
    * Абстрактный класс для арифметических операций
    */
public abstract class Operation implements Calculatable<Double> {
    /**
     * Левый операнд операции
     */
    public Calculatable<Double> leftValue;
    /**
     * Правый операнд операции
     */
    public Calculatable<Double> rightValue;
}
