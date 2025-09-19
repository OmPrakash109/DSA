package Strings_prev.StringBuilder;

import java.util.Scanner;

public class ReverseStringUsingSB {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String str = sc.nextLine();
        int len = str.length();
        StringBuilder sb = new StringBuilder("");

        for(int i = len - 1; i >= 0; i--)
        {
            sb.append(str.charAt(i));
        }
        System.out.println(sb.toString());
    }
}
