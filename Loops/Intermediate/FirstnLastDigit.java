package Loops.Intermediate;

import java.util.Scanner;

public class FirstnLastDigit {

    public static void calcFirstnLastDigit(int num) {
        int len = Integer.toString(num).length();
        int firstDigit = (int)(num / (Math.pow(10, len-1)));
        int lastDigit = num % 10;
        System.out.println("First digit: " + firstDigit + " | Last Digit: " + lastDigit);

    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        calcFirstnLastDigit(num);
    }
}
