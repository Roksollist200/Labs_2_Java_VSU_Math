package org.example;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Tree tree = new Tree(0);
        tree.expression = "(1+2)*(3-1)";

        TreeNode root = tree.createFormulaFromInfix();

        int result = tree.calcFormula(root);

        System.out.println("Выражение: " + tree.expression);
        System.out.println("Результат: " + result);
    }
}