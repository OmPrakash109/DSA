package Arsenal;

import java.util.Scanner;

public class AccessingEachDigitOfNum{
    public static void main(String[] args) {
        //since it involves digits, we use while loop
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        while (num > 0) {
            int lastDigit = num % 10;  // getting last digit - modulo (%) is used to get/print last digit of a number
            System.out.println(lastDigit); // removing last digit - division (/) is used to remove the last digit of a number
            num /= 10;
        }
    }
}

