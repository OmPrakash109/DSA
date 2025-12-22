package Loops.Intermediate;

import java.util.Scanner;

public class DigitsSum1toN {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        //1 to N
        for (int i = 1; i <= num; i++) {

            //for every i we need to calculate sum of digits
            //if we directly use i in while loop then it will become 0 everytime and outer for loop will never stop as i is 0 after every iteration which is <= n
            //so we store copy of i in differnt variable and do while loop in that variable so that i is not affected
            int copyOfI = i;
            int sum = 0;
            while(copyOfI > 0) {
                sum += copyOfI % 10;
                copyOfI /= 10;
            }
            System.out.println(i + "->" + sum);
        }
    }
}
