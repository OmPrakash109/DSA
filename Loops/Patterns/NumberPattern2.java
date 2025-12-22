package Loops.Patterns;

import java.util.Scanner;

public class NumberPattern2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int row = sc.nextInt();

        for(int i = 1; i <= row; i++) {
            for(int j = i; j >= 1; j--) {
                System.out.print(j + " ");   //here we are using inner loop variable as value of the column positions as well as position holder
            }
            System.out.println();
        }
    }
}
