package com.unknow.homework;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.util.Scanner;

public class AboutIAndO {
    public static void main(String[] args){
        /*关于out和err不同通道输出
        System.out.println("1");
        System.err.println("a");
        System.out.println("2");
        System.err.println("b");*/
        /*BufferedReader in = new BufferedReader(new InputStreamReader(System.in));
        String line = in.readLine();
        String[] token = line.split(" ");

        int a = Integer.parseInt(token[0]);
        String op = token[1];
        int b = Integer.parseInt(token[2]);

        System.out.println(a + op + b);

        int c = 0;

        switch (op) {
            case "+":
                c = a + b;
            case "-":
                c = a - b;
            case "*":
                c = a * b;
            case "/":
                c = a / b;
        }
        System.out.println("a" + op + "b" = c);
        */
// TODO Auto-generated method stub
Scanner in = new Scanner(System.in);
PrintWriter out = new PrintWriter(System.out, true);

out.print("请输入一个+|-|*|/的整数运算表达式: ");

int a = in.nextInt();
String op = in.next();
int b = in.nextInt();

int c = 0;

switch (op) {
case "+":
c = a + b;
break;
case "-":
c = a - b;
break;

case "*":
c = a * b;
break;

case "/":
c = a / b;
break;


}
out.println(a + op + b + "=" + c);

/*
System.out.println("1");
System.err.println("a");
System.out.println("2");
System.err.println("b");
System.out.println("3");
System.err.println("c");
*/		

    }
    
    
}
