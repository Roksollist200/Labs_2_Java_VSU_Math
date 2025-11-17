package org.example;

import java.util.Scanner;

import static java.lang.System.in;

public class Main {
    private static Scanner scanner;
    private static ExpressionResolver resolver;
    private static RpnTransformer transformer;
    private static String expression = "";

    public static void main(String[] args) {
        resolver = new ExpressionResolver();
        transformer = new RpnTransformer();
        scanner = new Scanner(in);
        boolean continueProgram = true;

        while (continueProgram) {
            int choice = showMenuMain();
            continueProgram = menuChoice(choice);
        }
        scanner.close();
    }

    private static int showMenuMain() {
        System.out.println("\nМеню");
        System.out.println("1 -> Ввести выражение");
        System.out.println("2 -> Показать в постфиксной записи выражение");
        System.out.println("3 -> Вычислить выражение");
        System.out.println("0 -> Завершить выполнение программы");
        System.out.print("Что хотите сделать: ");

        int number_choice = scanner.nextInt();
        scanner.nextLine();
        while (number_choice < 0 || number_choice > 3) {
            System.out.println("Ошибка ввода, повторите снова");
            System.out.print("Выберите снова: ");
            number_choice = scanner.nextInt();
            scanner.nextLine();
        }

        return number_choice;
    }

    private static boolean menuChoice(int choice) {
        switch (choice) {
            case 0:
                return choiceExit();

            case 1:
                choiceEnterExpression();
                return true;
            case 2:
                choiceShowRpn();
                return true;
            case 3:
                choiceCalculate();
                return true;
            default:
                return true;
        }
    }

    private static void choiceEnterExpression() {
        System.out.print("Введите математическое выражение: ");
        String input = scanner.nextLine();
        if (!input.trim().isEmpty()) {
            expression = input.trim();
            System.out.println("Выражение сохранено: " + expression);
        } else {
            System.out.println("Выражение не может быть пустым!");
        }
    }

    private static void choiceShowRpn() {
        if (expression == null || expression.trim().isEmpty()) {
            System.out.println("Выражение пустое, заполните, выбрав пункт 1");
        } else {
            try {
                String rpnExpression = transformer.transform(expression);
                System.out.println("Исходное выражение: " + expression);
                System.out.println("Постфиксная запись (RPN): " + rpnExpression);
            } catch (Exception e) {
                System.out.println("Ошибка при преобразовании: " + e.getMessage());
            }
        }
    }

    private static void choiceCalculate() {
        if (expression == null || expression.trim().isEmpty()) {
            System.out.println("Выражение пустое, заполните, выбрав пункт 1");
        } else {
            try {
                String rpnExpression = transformer.transform(expression);
                Double result = resolver.resolve(expression);
                System.out.println("Исходное выражение: " + expression);
                System.out.println("Постфиксная запись (RPN): " + rpnExpression);
                System.out.println("Результат: " + result);
            } catch (Exception e) {
                System.out.println("Ошибка при вычислении: " + e.getMessage());
            }
        }
    }

    private static boolean choiceExit() {
        System.out.println("Вы хотите завершить программу?");
        System.out.println("1 -> Да");
        System.out.println("2 -> Нет");
        int num = scanner.nextInt();
        scanner.nextLine();
        if (num == 1) {
            System.out.println("Программа завершена. До свидания!");
            return false;
        } else {
            System.out.println("Продолжаем работу...");
        }
        return true;
    }
}