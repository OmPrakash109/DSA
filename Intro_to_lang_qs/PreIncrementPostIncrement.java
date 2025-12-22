package Intro_to_lang_qs;

public class PreIncrementPostIncrement {
    public static void main(String[] args) {
        int a = 5; // a = 5
        int c = ++a; // a = 6 then c = 6
        int b = 5; // b = 5
        int d = b++; // d = 5 then b = 6

        System.out.println(a);
        System.out.println(b);
        System.out.println(c);
        System.out.println(d);
        System.out.println("............");

        int a2 = 5;
        int b2 = --a2;
        int c2 = 5;
        int d2 =  c2--;

        System.out.println(a2);
        System.out.println(b2);
        System.out.println(c2);
        System.out.println(d2);
        System.out.println("...............");

        int a3 = 5;
        int b3 = 7;

        int c3 = a3++ + ++b3 + a3 + ++a3;
        System.out.println(c3);

    }
}
