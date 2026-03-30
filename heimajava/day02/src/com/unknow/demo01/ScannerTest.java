package com.unknow.demo01;

public class ScannerTest {
    public static void main(String[] args) {
        java.util.Scanner sc = new java.util.Scanner(System.in);
        int num = sc.nextInt();
        System.out.println("输入的整数是：" + num);
        sc.close();
}
}
