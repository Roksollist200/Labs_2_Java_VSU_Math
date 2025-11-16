package org.example;

/**
 * Класс TreeNode, который описывает узел дерева для использования математических выражений
 */
public class TreeNode {
    char data;
    TreeNode left;
    TreeNode right;

    /**
     *Конструктор по умолчанию
     */
    public TreeNode(){};

    /**
     * Конструктор с параметром, создает узел с уже известными данными
     * @param ch хранит в себе значения данных либо цифра от 0 до 9, либо оператор (+, -, *, /)
     */
    public TreeNode(char ch){
        data = ch;
        left = null;
        right = null;
        };
    private TreeNode getLeft(){
        return  left;
    }
    private TreeNode getRight(){
        return right;
    }
    private char  getData(){
        return data;
    }

    }

