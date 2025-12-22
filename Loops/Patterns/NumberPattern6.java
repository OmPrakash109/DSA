package Loops.Patterns;

import java.util.Scanner;

public class NumberPattern6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int row = sc.nextInt();
        for (int i = 1; i <= row; i++) {
            for (int j = 1; j <= row; j++) {
               if ((j-1) % 2 == 0) {
                   System.out.print("0");       //printing 0 at even position
               } else {
                   System.out.print("1");       // printing 1 at odd position
               }
            }
            System.out.println();
        }

    }
}
