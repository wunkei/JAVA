package com.unknow.homework;

public class SwitchPratice {
    public static void main(String[] args) {
        java.util.Scanner sc = new java.util.Scanner(System.in);
        String week = sc.next();//不读取空格
        /*String week = sc.nextLine();
        读取空格*/
        /*switch (week) {
            case "Monday":
                System.out.println("星期一");
                break;
            case "Tuesday":
                System.out.println("星期二");
                break;
            case "Wednesday":
                System.out.println("星期三");
                break;
            case "Thursday":
                System.out.println("星期四");
                break;
            case "Friday":
                System.out.println("星期五");
                break;
            case "Saturday":
                System.out.println("星期六");
                break;
            case "Sunday":
                System.out.println("星期日");
                break;
            default:
                System.out.println("输入错误");
        }*/
        switch (week){
            case "Monday" -> System.out.println("星期一");
            case "Tuesday" -> System.out.println("星期二");
            case "Wednesday" -> System.out.println("星期三");
            case "Thursday" -> System.out.println("星期四");
            case "Friday" -> System.out.println("星期五");
            case "Saturday" -> System.out.println("星期六");
            case "Sunday" -> System.out.println("星期日");
            default -> System.out.println("输入错误");
        }
        switch (week){
            case "Monday","Tuesday","Wednesday","Thursday","Friday"-> System.out.println("工作日");
            case "Saturday","Sunday"-> System.out.println("休息日");
            default -> System.out.println("输入错误");
        }
        switch (week){
            case "Monday" :;
            case "Tuesday" :;
            case "Wednesday" :;
            case "Thursday" :;
            case "Friday" :
                System.out.println("工作日");
                break;
            case "Saturday" :;
            case "Sunday" :
                System.out.println("休息日");
                break;
                default:
                    System.out.println("输入错误");

        }
    }
}
