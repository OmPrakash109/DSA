package Strings_prev.Beginner;

import java.util.Scanner;

public class StringBasics1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String a = sc.next(); // .next() takes a word a input
        sc.nextLine();
        String b = sc.nextLine(); // .nextLine() takes a line as input

        System.out.println(a);
        System.out.println(b);
        System.out.println(a.length());
        System.out.println(b.length());

        System.out.println(a + " " + b);
        a = a.concat(b);
        System.out.println(a);

        String c = "Good Morning";
        System.out.println(c.charAt(1));
        System.out.println(c.charAt(5));


    }
}
