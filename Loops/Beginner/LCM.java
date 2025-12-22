package Loops.Beginner;

import java.util.Scanner;

public class LCM {

    public static int calcGCD(int num1, int num2) {
        while (num2 % num1 != 0) {
            int rem = num2 % num1;
            num2 = num1;
            num1 = rem;
        }
        return num1;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num1 = sc.nextInt();
        int num2 = sc.nextInt();
        int GCD = calcGCD(num1, num2);
        int LCM = (num1 * num2)/GCD;  //HCF * LCM = n1 * n2;
        System.out.println(LCM);
    }
}
