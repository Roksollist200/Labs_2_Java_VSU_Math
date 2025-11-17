package org.example;

import org.example.library.Calculatable;

    /**
    * Класс для того, чтобы вычислять математические выражения с помощью префиксной
    * строки и вычисляющий результат
    */
public class ExpressionResolver {
    private RpnTransformer transformer = new RpnTransformer();
    private OperationResolver resolver = new OperationResolver();

    public Double resolve(String expression) {
        String reverseExpression = transformer.transform(expression);
        Calculatable<Double> result = resolver.resolve(reverseExpression);

        return result.calculate();
    }

}
