package com.unknow.homework;

public class BlindDate {
    public static void main(String[] args) {
        java.util.Scanner scanner = new java.util.Scanner(System.in);
        System.out.println("please enter your fashion coefficient:");
        int fashionCoefficient1 = scanner.nextInt();
        System.out.println("please enter her fashion coefficient:");
        int fashionCoefficient2 = scanner.nextInt();
        //way 1
        boolean result = fashionCoefficient1 > fashionCoefficient2;
        System.out.println(result);
        //way 2
        if(fashionCoefficient1 > fashionCoefficient2)
            System.out.println("true");
        else System.out.println("false");
        scanner.close();
    }
}
