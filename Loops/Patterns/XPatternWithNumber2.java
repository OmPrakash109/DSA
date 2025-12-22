package Loops.Patterns;

import java.util.Scanner;

public class XPatternWithNumber2 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int rows = sc.nextInt();

        int num = 1;
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < rows; j++) {
                if (i == j || i + j == rows - 1) {
                    System.out.print(num);
                } else {
                    System.out.print(" ");
                }
            }

            System.out.println();

            if (i >= (rows/2)) {
                num--;
            } else {
                num++;
            }
        }
    }
}
