package Loops.Intermediate;

import java.util.Scanner;

public class BinaryToDecimal {

    public static int binaryToDecimal(int binaryValue) {
        int sum = 0;
        int powerOf2 = 0;
        while (binaryValue > 0) {
            sum += (binaryValue % 10) * Math.pow(2, powerOf2);
            binaryValue /= 10;
            powerOf2++;
        }
        return sum;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
         int binaryValue = sc.nextInt();
         int decimalValue = binaryToDecimal(binaryValue);
        System.out.println(decimalValue);
    }
}
