package com.unknow.homework;

public class WhilePratice {
    public static void main(String[] args) {
        int times = 0 ,mountainheight = 8844430;
        double paperheight = 0.1;
        while(paperheight <= mountainheight)
        {paperheight *= 2;
            times++;
        }
        System.out.println("第" + times + "次翻倍后纸的高度为" + paperheight);
    }
}
