package org.example;

import org.example.library.Calculatable;

    /**
     * Класс для представления строки в число
    */
public class Operand implements Calculatable<Double> {
    private Double number;

    /**
     * Создаёт новый операнд из строки, преобразует его число типа Double
     * и если это не получается, то вызвает исключение
     *
     * @param stringNum представление числа в виде строки
     */
    public Operand(String stringNum) {
        try {
            number = Double.parseDouble(stringNum);
        } catch (NumberFormatException error) {
            throw error;
        }
    }

    /**
     * Возвращает числовое значение оперенда
     *
     * @return операнд типа Double
     */
    @Override
    public Double calculate() {
        return number;
    }
}
