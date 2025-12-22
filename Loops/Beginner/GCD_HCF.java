package Loops.Beginner;

import java.util.Scanner;

public class GCD_HCF {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num1 = sc.nextInt();
        int num2 = sc.nextInt();

        while (num2 % num1 != 0) {
            //swap
            int rem = num2 % num1;
            num2 = num1;
            num1 = rem;
        }
        System.out.println("GCD of the two numbers is: " + num1);
    }
}
