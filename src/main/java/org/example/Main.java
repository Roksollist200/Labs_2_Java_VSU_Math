package org.example;

import org.example.library.Calculatable;

public class Main {
    public static void main(String[] args) throws Exception {
        ExpressionResolver resolver = new ExpressionResolver();
        RpnTransformer transformer = new RpnTransformer();
        String expression  =  " (12 + 15) * 16 ";

        String result = transformer.transform(expression);
        System.out.println(expression + " = " + result);
        String expression1 = "(1-1)";
        String expression2 = "2+2*2";
        String expression3 = "4/0";
        String expression4 = "12 - 15 + 16";

        

        System.out.println(expression1 + " = " + resolver.resolve(expression1));
        System.out.println(expression2 + " = " + resolver.resolve(expression2));
        System.out.println(expression3 + " = " + resolver.resolve(expression3));
        System.out.println(expression4 + " = " + resolver.resolve(expression4));

        // Написать тесты, проверяющие RpnTransformer +
        // Написать тесты, проверяющие OperationResolver (туда закидывать строки уже в постфиксной форме)
        // Написать тесты для проверки всей системы ExpressionResolver
    }
}