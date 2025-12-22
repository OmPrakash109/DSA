package Loops.Patterns;

//          Input - 4
//
//                ********
//                ***  ***
//                **    **
//                *      *
//                **    **
//                ***  ***
//                ********

import java.util.Scanner;

public class DiamondReverse {
    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);

        int size = sc.nextInt();
        int upperPart = size;
        int lowerPart = size - 1;

        //UPPER PART --------
        int star = size;
        int space = 0;
        for (int i = 1; i <= upperPart; i++) {

            //left side stars
            for (int j = 1; j <= star; j++) {
                System.out.print("*");
            }

            //middle spaces
            for (int j = 1; j <= space; j++) {
                System.out.print(" ");
            }

            //right side stars
            for (int j = 1; j <= star; j++) {
                System.out.print("*");
            }

            space += 2;
            star--;

            System.out.println();
            }

        //LOWER PART --------------
        star = 2;
        space = 2*size - 4;   // space = space - 2, as in previous step i.e. last iteration of upper part, space became (2 x size - 2) which is max, so if we subtract 2 from this it will fit in the number of spaces for row below it

        for (int i = 1; i <= lowerPart; i++) {

            // left side stars
            for (int j = 1; j <= star; j++) {
                System.out.print("*");
            }

            //middle spaces
            for (int j = 1; j <= space; j++) {
                System.out.print(" ");
            }

            //right side start
            for (int j = 1; j <= star; j++) {
                System.out.print("*");
            }

            star++;
            space -= 2;
            System.out.println();
        }
    }
}



