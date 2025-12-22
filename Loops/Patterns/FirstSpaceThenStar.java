package Loops.Patterns;

import java.util.Scanner;

public class FirstSpaceThenStar {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int row = sc.nextInt();
        int space = row-1;
        int star = 1;

        //space, star
        for (int i = 1; i <= row; i++) { // outer loop ~ row(determines rows/number of lines)

            //print space
            for(int j=1; j<=space; j++) {
                System.out.print(" ");
            }

            //print star
            for(int j = 1; j <= star; j++) {
                System.out.print("*");
            }
            System.out.println();
            space--;
            star++;
        }

    }
}
