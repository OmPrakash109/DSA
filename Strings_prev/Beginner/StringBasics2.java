package Strings_prev.Beginner;

import java.util.Scanner;

public class StringBasics2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String a = "Saksham";
        System.out.println(a);

        String b = a.substring(0, 5);  // to get/print the part of the string, excluding end limit
        System.out.println(b);

        //String is Immutable

        String c = "abc";  // c in stack memeory will point to memory block allocated to string "abc" in heap memory
        String d = "def";
        System.out.println(c);

        c = c + d;    // here c in heap memory will point to concatenation of c and d which is a new string at new memory block allocation, so c will now point to new memory block allocated
        System.out.println(c);

        String e = "abc";
        String f = "def";
        String g = "abc";
        String h = "adc";

        System.out.println("..................");

        // a.compareTo(b) - used to compare two strings and give the difference of ascii value of first character that is different in both the  strings, if equal then gives 0, if a is bigger then difference is positive, if a is smaller than b, then gives negative
        System.out.println(e.compareTo(f)); //for comparing characters, we use ==
        System.out.println(e.compareTo(g));
        System.out.println(e.compareTo(h));
        System.out.println(f.compareTo(h));
        // - (maths)
        System.out.println('a' - 'd');

    }
}
