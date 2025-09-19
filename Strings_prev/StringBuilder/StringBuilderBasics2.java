package Strings_prev.StringBuilder;

import java.util.Scanner;

public class StringBuilderBasics2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        StringBuilder sb = new StringBuilder("abcdef");

        for(int i = 0; i < sb.length(); i++)
        {
            System.out.println(sb.charAt(i));
        }

        sb.append("g");
        System.out.println(sb);
    }
}
