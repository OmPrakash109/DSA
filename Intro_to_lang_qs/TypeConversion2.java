package Intro_to_lang_qs;

import java.util.Scanner;

public class TypeConversion2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        //converting Integer to String
        int a1 = 123;
        String b1 = Integer.toString(a1);
        System.out.println(a1);
        System.out.println(b1);
        System.out.println(b1.getClass().getSimpleName()); //checking the type of b1 as String is a class


        //converting String to Integer (The string should be some meaningful number)
        String a2 = "456";
        int b2 = Integer.parseInt(a2);
        System.out.println(a2);
        System.out.println(b2);
        System.out.println(b2*2); //checking the type of b2 by doing some arithmetic operation as int is a primitive data type so can't check type directly


        //converting character to Integer

        //If we don't subtract '0' from character then it'll convert the character value to its ASCII value when we convert in integer
        char a3 = '1';
        int b3 = a3;
        System.out.println(a3);
        System.out.println(b3);

        char a4 = '1';
        int b4 = a4 - '0';
        System.out.println(a4);
        System.out.println(b4);

    }
}
