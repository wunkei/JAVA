package com.unknow.homework;

public class HeightCompare {
    public static void main(String[] args) {
        java.util.Scanner sc=new java.util.Scanner(System.in);
        int height1 = sc.nextInt();
        int height2 = sc.nextInt();
        int height3 = sc.nextInt();
        int Max = height1 > height2 ? height1 : height2;
        Max = Max > height3 ? Max : height3;
        System.out.println(Max);
    }
}
