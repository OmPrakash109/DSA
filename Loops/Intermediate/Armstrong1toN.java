package Loops.Intermediate;

import java.util.Scanner;

public class Armstrong1toN {

    public static void calcArmstronguptoN(int start, int end) {
        for(int i = start; i <= end; i++){
            int sum = 0; //Concept - NEVER change the value of i
            int newI = i; //we are storing the value of i in other new variable as if we don't then the value of i will always become 0 after while operation and for loop will not run as expected, and also this helps us to retain the original value of i for comparison at last for checking armstrong or not
            int numOfDigits = Integer.toString(newI).length();

            while (newI > 0) {
                sum += Math.pow(newI % 10, numOfDigits);
                newI /= 10;
            }
            if (i == sum) {
                System.out.println(i);
            }

        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int start = sc.nextInt();
        int end = sc.nextInt();
        calcArmstronguptoN(start, end);

    }
}

