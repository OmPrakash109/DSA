package Loops.Intermediate;

import java.util.Scanner;

public class Fibonacci {

    public static void calcFibonacci(int num) {
        int firstTerm = 0;
        int secondTerm = 1;
        for (int i = 0; i < num; i++) {
            System.out.print(firstTerm + " ");
            //swap
            int nextTerm = firstTerm + secondTerm;
            firstTerm = secondTerm;
            secondTerm = nextTerm;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of fibonacci(upto what number): ");
        int num = sc.nextInt();
        calcFibonacci(num);
    }
}
