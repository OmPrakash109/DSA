package Loops.Intermediate;

import java.util.Scanner;

public class FirstNWhoseSumK {

    public static void firstNNumbersWithSumK(int noOfNumbers, int sumOfDigits) {
        int count = 0;
        int num = 1;
        while(count != noOfNumbers) {
            int numCopy = num;
            int sum = 0;
            while(num > 0) {
                sum += num % 10;
                num /= 10;
            }

            num = numCopy;

            if(sum == sumOfDigits) {
                System.out.println(num);
                count++;
            }
            num++;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number of numbers upto which sum is to be found: ");
        int N = sc.nextInt();
        System.out.println("Enter the sum of digits for each number: ");
        int K = sc.nextInt();
        firstNNumbersWithSumK(N, K);
    }
}

