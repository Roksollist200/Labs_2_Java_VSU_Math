package org.example.operation.impl;

import org.example.library.Calculatable;
import org.example.operation.Operation;

public class MulOperation extends Operation {

    public MulOperation(
        Calculatable<Double> leftValue,
        Calculatable<Double> rightValue
    ) {
        this.leftValue = leftValue;
        this.rightValue = rightValue;
    }

    @Override
    public Double calculate() {
        return leftValue.calculate() * rightValue.calculate();
    }
}
