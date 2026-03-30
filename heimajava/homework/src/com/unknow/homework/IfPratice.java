package com.unknow.homework;

public class IfPratice {
    public static void main(String[] args) {
        java.util.Scanner sc = new java.util.Scanner(System.in);
        System.out.println("please enter you capacityLiquor:");
        int capacityLiquor = sc.nextInt();
        if(10 <= capacityLiquor)
            System.out.println("OMD my baby!");
        else System.out.println("Noway my son!");
    }
}
