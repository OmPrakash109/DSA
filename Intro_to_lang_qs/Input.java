package Intro_to_lang_qs;

import java.util.Scanner;

public class Input {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        char ch = sc.next().charAt(0);
        int n = sc.nextInt();
        float f = sc.nextFloat();

        System.out.println(ch);
        System.out.println(n);
        System.out.println(f);
    }
}
