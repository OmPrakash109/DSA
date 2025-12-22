package Loops.Intermediate;

//An Armstrong number is a positive m-digit number that is equal to the sum of the mth powers of their digits. It is also known as pluperfect, or Plus Perfect, or Narcissistic number. It is an OEIS sequence A005188.
import java.util.Scanner;

public class ArmstrongNo {
    public static boolean isArmstrongNumber(int num) {
        int copyOfNum = num;  //  we store the value of num into another new variable as if we directly operate on num then it'll lost it's original value and thus we can't compare it with sum at end
//        int numberOfDigits = 0;
//        //Counting number of digits in the given number using while loop
//        while (num > 0) {
//            num /= 10;
//            numberOfDigits++;
//        }
//        num = copyOfNum;

        //Couting number of digits in the given number using String conversion
        int numberOfDigits = Integer.toString(num).length();

        int sum = 0;
        while(num > 0) {
            sum += Math.pow(num % 10, numberOfDigits);
            num /= 10;
        }
        num = copyOfNum;
        return sum == num;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        boolean result = isArmstrongNumber(num);
        System.out.println(result ? "Armstrong Number" : "Not an armstrong number");
    }
}
