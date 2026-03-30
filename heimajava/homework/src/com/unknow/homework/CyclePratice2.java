package com.unknow.homework;
import java.util.Scanner;

public class CyclePratice2 {
    public static void main(String[] args) {
        /*int num1,num2,num3 = 0,time = 0;
        Scanner sc = new Scanner(System.in);
        num1 = sc.nextInt();
        num2 = sc.nextInt();

        while(num3 < num1)
        {
            ++time;
            num3 = num2 * time;
        }
        if(num3 == num1) {
            System.out.println(time);
            System.out.println(0);
        }
        else {
            System.out.println(time - 1);
            System.out.println(num1 - num3 + num2);
        }*/
        int num1,num2,time = 0;
        Scanner sc = new Scanner(System.in);
        num1 = sc.nextInt();
        num2 = sc.nextInt();
        while(num1 >= num2)
        {
            num1 -= num2;
            ++time;
        }
        System.out.println("商为" + time);
        System.out.println("余数为" + num1);

    }
}
