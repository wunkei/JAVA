package com.unknow.homework;

public class TypeChange {
    public static void main(String[] args) {
        int num1 = 1,num2 = 2 ;
        byte num4 = 4,num5 = 5;
        short num6 = 6,num7 = 7;
        char let1 = 'a',let2 = 'b';
        double num8 = 8.0;

        System.out.println(num1 + num2);//int
        System.out.println(num1 + num4);//int
        System.out.println(num1 + num6);//int
        System.out.println(num1 + let1);//int
        System.out.println(num4 + num5);//int
        System.out.println(num6 + num7);//int
        System.out.println(let1 + let2);//int
        System.out.println(num1 + num8);//double
        int num9 = (int) num8;//enforce type change
        System.out.println(num9);//int
        System.out.println((int)let1);//int



    }
}
