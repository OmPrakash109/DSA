package Loops.Patterns;

import java.util.Scanner;

public class Diamond2_StarIncBy2 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter number of rows in your Diamond Pattern: ");
        int rows = sc.nextInt();

        int upperPart = rows/2 + 1;
        int lowerPart = rows/2;

        int space = rows - 1;
        int star = 1;

        //Upper Part
        for (int i = 1; i <= upperPart; i++) {

            //space
            for (int j = 1; j <= space; j++) {
                System.out.print(" ");
            }

            //star
            for (int j = 1; j <= star; j++) {
                System.out.print("* ");
            }

            space -= 2;
            star += 2;
            System.out.println();
        }

        //Lower Part
        space = 2;
        star = rows - 2; // or star = star - 4, as star reached its max value in previous operation which was Last calculation part of Upper Triangle part, which is equal to row number, so we subract 2 to make the number of stars equla to max(row) and then again sub 2 make it fit in below that row

        for (int i = 1; i <= lowerPart; i++) {

            //space
            for (int j = 1; j <= space; j++) {
                System.out.print(" ");
            }

            //star
            for (int j = 1; j <= star; j++) {
                System.out.print("* ");
            }

            System.out.println();
            space += 2;
            star -= 2;
        }
    }
}