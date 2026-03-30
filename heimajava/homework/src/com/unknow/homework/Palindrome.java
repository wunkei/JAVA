package com.unknow.homework;
import java.util.Scanner;

public class Palindrome {
    public static void main(String[] args) {
        /*int num1, num2, numofnum = 0, num3 = 0;
        Scanner sc = new Scanner(System.in);
        num1 = num2 = sc.nextInt();

        while (num2 % 10 != 0) {
            numofnum += 1;
            num2 /= 10;
        }
        num2 = num1;
        for (int i = 0; i < numofnum; i++) {
            int l = num1 % 10;
            num1 /= 10;
            int l2 = l;
            for (int j = 1; j < numofnum - i; j++) {
                l2 *= 10;
            }
            num3 += l2;

        }
        if (num3 == num2)
            System.out.println("是回文数");
        else
            System.out.println("不是回文数");*/
        int num1,num2,num3 = 0;
        Scanner sc = new Scanner(System.in);
        num1 = num2 =sc.nextInt();
        while (num1 != 0)
        {
            int l = num1 % 10;
            num1 /= 10;
            num3 = num3 * 10 + l;
        }
        if (num3 == num2)
            System.out.println("是回文数");
        else
            System.out.println("不是回文数");
    }
}
