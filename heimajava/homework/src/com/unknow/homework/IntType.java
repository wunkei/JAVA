package com.unknow.homework;

public class IntType{
    public static void main(String[] args)
    {
        int a = 5;
        Integer obj = a;
        System.out.println(obj.toHexString(a));
        System.out.println(Integer.toHexString(a));
    }
}