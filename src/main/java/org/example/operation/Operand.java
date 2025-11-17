package org.example.operation;

import org.example.library.Calculatable;

    /**
    * Класс для представления числа в выражении
    */
public class Operand implements Calculatable<Double> {
    private double data;

    /**
     * Создает новую операнду с целочисленным значением
     *
     * @param data значение операнды
     */
    public Operand(int data) {
        this.data = data;
    }
    /**
     * Возвращает значение опернда
     *
     * @return числовое значение типа Double
     */
    @Override
    public Double calculate() {
        return data;
    }
}
