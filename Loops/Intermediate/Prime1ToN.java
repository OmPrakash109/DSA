package Loops.Intermediate;

import java.util.Scanner;

public class Prime1ToN {

    public static void prime1ToN(int num) {
        if (num <= 1){
            System.out.println("Invalid Input");
        }
        for (int i = 2; i <= num; i++) {
            int flag = 1;
            for (int j = 2; j*j <= i; j++) {
                if (i % j == 0) {
                    flag = 0;
                }
            }
            if (flag == 1) {
                System.out.println(i);
            }
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number upto which you want the prime numbers from 1: ");
        int upperRange = sc.nextInt();
        prime1ToN(upperRange);
    }
}
