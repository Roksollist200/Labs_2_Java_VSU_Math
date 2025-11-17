import junit.framework.Assert;
import org.example.OperationResolver;
import org.example.RpnTransformer;
import org.example.library.Calculatable;
import org.example.operation.*;

import java.util.HashMap;

import static junit.framework.Assert.assertEquals;
import static junit.framework.Assert.assertNotNull;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertTrue;


public class Test {
    RpnTransformer transformer = new RpnTransformer();
    String result;
    OperationResolver resolver = new OperationResolver();

    @org.junit.Test
    //Простая операция сложения
    public void testTransformSimpleAddition() {
        String expression = "4+8";
        String expected = "4 8 +";
        String result = transformer.transform(expression);
        assertEquals(expected, result);
    }
    @org.junit.Test
    //Операция с одним числом
    public void testTransformSingle(){
        String expression = " 13 ";
        String expected = "13";
        String result = transformer.transform(expression);
        assertEquals(expected, result);
    }

    //Несколько операций одного приоритета
    @org.junit.Test
    public void testTransformOfEqualPriority() {
        String expression = " 12 - 15 + 16 ";
        String expected = "12 15 - 16 +";
        String result = transformer.transform(expression);
        assertEquals(expected, result);
    }

    //Операция со скобками
    @org.junit.Test
    public void testTrasformWithBrackets()
    {
        String expression = " (12 + 15) * 16 ";
        String expected = "12 15 + 16 *";
        String result = transformer.transform(expression);
        assertEquals(expected, result);
    }
     //Операция когда приоритеты разные
    @org.junit.Test
    public void testTransformOfNotEqualPriority(){
        String expression = " 12 - 15 * 16 ";
        String expected = "12 15 16 * -";
        String result = transformer.transform(expression);
        assertEquals(expected, result);
    }
//Тесты  д
    @org.junit.Test
    public void  testMinus(){
        String expression = "12 4 -";
        double expected = 8.0;
        Calculatable<Double> calculatable = resolver.resolve(expression);
        double result = calculatable.calculate();
        assertEquals(expected, result);
    }
    @org.junit.Test
    public void testPlus(){
        String expression = "4 4 +";
        double expected = 8.0;
        Calculatable<Double> calculatable = resolver.resolve(expression);
        double result = calculatable.calculate();
        assertEquals(expected, result);
    }

    @org.junit.Test
    public void testMultiplay(){
        String expression = "3 4 *";
        double expected = 12.0;
        Calculatable<Double> calculatable = resolver.resolve(expression);
        double result = calculatable.calculate();
        assertEquals(expected, result);
    }

    @org.junit.Test
    public void testDiv(){
        String expression = "3 4 /";
        double expected = 0.75;
        Calculatable<Double> calculatable = resolver.resolve(expression);
        double result = calculatable.calculate();
        assertEquals(expected, result);
    }

    @org.junit.Test
    public void testResolver1(){
        String expression = "3 4 5 * -";                    //3 - 4*5
        double expected = -17.0;
        Calculatable<Double> calculatable = resolver.resolve(expression);
        double result = calculatable.calculate();
        assertEquals(expected, result);
    }
    @org.junit.Test
    public void testResolverWithBrackets(){
        String expression = "3 4 5 - *";            //3 * (4-5)
        double expected = -3.0;
        Calculatable<Double> calculatable = resolver.resolve(expression);
        double result = calculatable.calculate();
        assertEquals(expected, result);
    }

    @org.junit.Test
    public void testResolverWithBrackets2(){
        String expression = "5 6 15 3 - * +";       // 5 + (6 * (15 - 3) = 77
        double expected = 77.0;
        Calculatable<Double> calculatable = resolver.resolve(expression);
        double result = calculatable.calculate();
        assertEquals(expected, result);

    }
    @org.junit.Test
    public void testResolverWithBrackets3(){
        String expression = "15 2 + 17 13 - * 4 /" ;             //((15+2)*(17-13))/4 = (17*4)/4 =17
        double expected = 17.0;
        Calculatable<Double> calculatable = resolver.resolve(expression);
        double result = calculatable.calculate();
        assertEquals(expected, result);
    }

    @org.junit.Test
    public void testResolverWithToManyBrackets(){
        String expression = "12 13 + 4 2 - * 5 6 + 6 1 - * +";           //((12 + 13) * (4 - 2)) + ((5 + 6) * (6 - 1))
        double expected = 105.0;
        Calculatable<Double> calculatable = resolver.resolve(expression);
        double result = calculatable.calculate();
        assertEquals(expected, result);
    }
    @org.junit.Test
    public void testNegativeNumbers() {
        String expression = "-3 2 *";
        double expected = -6.0;
        Calculatable<Double> calculatable = resolver.resolve(expression);
        double result = calculatable.calculate();
        assertEquals(expected, result);
    }

    @org.junit.Test
    public void testNotOperand(){
        String expression = "* - +";
        Calculatable<Double> calculatable = resolver.resolve(expression);
        assertNull(calculatable);
    }
    @org.junit.Test
    public void testMulAndDivHaveHigherPriority() {
        HashMap<String, Integer> ops = Operations.getOperationsWithPriorities();

        assertTrue(ops.get("*") < ops.get("+"));
        assertTrue(ops.get("/") < ops.get("-"));
    }




}
