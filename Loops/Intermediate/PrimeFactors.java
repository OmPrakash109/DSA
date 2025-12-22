package Loops.Intermediate;

import java.util.Scanner;

public class PrimeFactors {

    public static boolean isPrime(int num) {
        for (int i = 2; i <= Math.sqrt(num); i++) {
            if (num % i == 0) {
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        for (int i = 2; i <= num; i++) {
            if (num % i == 0 && isPrime(i)) {
                System.out.print(i + " ");
            }
        }
    }
}
