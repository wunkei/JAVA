package com.unknow.homework;

import java.util.Scanner;

public class Number6 {
    public static void main(String[] args) {
        java.util.Scanner sc = new java.util.Scanner(System.in);
        int num1 = sc.nextInt();
        int num2 = sc.nextInt();
        boolean b1 = num1 == 6 || num2 == 6 || (num1 + num2) % 6 ==0;
        System.out.println(b1);
    }
}
