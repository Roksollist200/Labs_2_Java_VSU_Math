package org.example;

/**
 * Класс дерева - формулы
 */
public class Tree {
    TreeNode root;
    int index;                          //отвечает за сдвиг в строчке
    String expression;

    /**
     * Конструткор с параметрами
     * @param i отвечает за индекс сдвига в строке
     */
    public Tree(int i) {
        root = new TreeNode();
        index = i;

    }

    private boolean isDigit(char ch) {
        return ch == '0' || ch == '1' || ch == '2' || ch == '3' || ch == '4' ||
                ch == '5' || ch == '6' || ch == '7' || ch == '8' || ch == '9';

    }

    private boolean isSpace(char ch) {
        return ch == ' ';

    }

    private void skipSpace() {
        char ch = expression.charAt(index);
        while (index < expression.length() && isSpace(ch)) {
            index++;
        }
    }

    private boolean isBracket(char ch) {
        return ch == '(' || ch == ')';
    }

    private boolean isOperator(char ch) {
        return ch == '+' || ch == '-' || ch == '*' || ch == '/';
    }

    private int priority(char ch) {
        int priority = 0;
        if (ch == '+' || ch == '-') {
            priority = 1;
        }
        if (ch == '*' || ch == '/') {
            priority = 2;
        }
        if (isBracket(ch)) {
            priority = 0;
        }
        if (isSpace(ch)) {
            priority = -1;
        }

        return priority;
    }

    public TreeNode createFormulaFromInfix() {
        if (expression == null || expression.isEmpty()) {
            throw new IllegalArgumentException("Выражение должно иметь не пустое поле");
        }
        skipSpace();
        while (index != expression.length()) {
            char ch = expression.charAt(index);
            TreeNode node = new TreeNode();
            if (isDigit(ch)) {                      //если символ - число
                node.data = ch;
                node.left = null;
                node.right = null;
                index++;
                return node;
            } else if (isBracket(ch) && ch == '(') {
                index++;
                node = createFormulaFromInfix();
                skipSpace();


                if (index < expression.length() && expression.charAt(index) == ')') {
                    index++;
                    return node;
                }
                char operator = expression.charAt(index);
                if (!isOperator(operator)) {
                    throw new RuntimeException("Ожидался оператор, найдено: " + operator);
                }
                TreeNode operatorNode = new TreeNode(operator);
                operatorNode.left = node;
                index++;
                operatorNode.right = createFormulaFromInfix();
                skipSpace();
                if (index < expression.length() && expression.charAt(index) == ')') {
                    index++;
                }
                return operatorNode;
            }
        }
        return null;
    }


    public int calcFormula(TreeNode root) {
        if (root.left == null && root.right == null) {
            return root.data - '0';
        } else {
            assert root.left != null;
            int resultLeft = calcFormula(root.left);
            int resultRight = calcFormula(root.right);
            int p = priority(root.data);
            switch (p) {
                case 1:
                    if (root.data == '+')
                        return resultLeft + resultRight;
                    if (root.data == '-')
                        return resultLeft - resultRight;
                    break;
                case 2:
                    if (root.data == '*')
                        return resultLeft * resultRight;
                    if (root.data == '/')
                        return resultLeft / resultRight;
                    break;
            }
        }
        return -1;
    }
}




