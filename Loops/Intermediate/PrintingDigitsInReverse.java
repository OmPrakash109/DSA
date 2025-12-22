package Loops.Intermediate;

import java.util.Scanner;

public class PrintingDigitsInReverse {
    public static void main(String[] args) {
        //since it involves digits, we use while loop
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        while (num > 0) {
            int lastDigit = num % 10;  // modulo (%) is used to get/print last digit of a number
            System.out.println(lastDigit); // division (/) is used to remove the last digit of a number
            num /= 10;
        }
    }
}
