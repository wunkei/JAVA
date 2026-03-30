package com.unknow.homework;

import java.util.Scanner;

public class TheFirstJavaHomeworkAboutScanner {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        StringBuilder builder = new StringBuilder();
        int num = 0;
        String line = in.nextLine();
        builder.append(line).append("\n");
        int leng = builder.length();

        for(int i = 0; i < leng; i++) {
            char c = builder.charAt(i);
            if(c == 'a' || c == 'o' || c == 'e' || c == 'i' || c == 'u' || c == 'A' || c == 'O' || c == 'E' || c == 'I' || c == 'U')
            ++num;
        }

        System.out.println(num);

        in.close();
    }
}
