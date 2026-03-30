package com.unknow.logicOperatorDemo;

public class LogicOperatorDemo01 {
    public static void main(String[] args) {
        int num1 = 2;
        boolean b1 = ++num1 > 2 && 2 < 3;
        --num1;
        System.out.println(b1);
        b1 = num1++ > 2 && 2 < 3;
        System.out.println(b1);
        System.out.println(1 & 2);
    }
}
