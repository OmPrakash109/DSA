package Loops.Intermediate;

import java.util.Scanner;

public class AllFactors {

    public static void calcFactors(int num) {
        for (int i = 1; i <= num; i++) {
            if (num % i == 0) {
                System.out.print(i + " ");
            }
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        calcFactors(num);
    }
}
