package Loops.Intermediate;

import java.util.Scanner;

public class Palindrome {

    public static boolean isPalindrome(int num) {
        String num1 = Integer.toString(num);
        String num2 = new StringBuilder(num1).reverse().toString();
        return num1.equals(num2);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        System.out.println(isPalindrome(num) ? "Palindrome" : "Not a Palindrome");
    }
}
