package com.unknow.homework;

public class Operators {
    public static void main(String[] args) {
        java.util.Scanner scanner = new java.util.Scanner(System.in);
        System.out.println ("please enter a number");
        int num = scanner.nextInt();
        System.out.println(num / 100);
        System.out.println(num / 10 % 10);
        System.out.println(num % 10);
    }
}
