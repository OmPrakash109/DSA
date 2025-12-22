package Loops.Patterns;

//          Input - 5
//
//                *****
//               *   *
//              *   *
//             *   *
//            *****

import java.util.Scanner;

public class HollowParallelogram {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int rows = sc.nextInt();

        int space = rows - 1;
        for (int i = 1; i <= rows; i++) {

            //space
            for (int j = 1; j <= space; j++) {
                System.out.print(" ");
            }

            //star
            if (i == 1 || i == rows) {
                //all stars for 1st and last rows
                for (int j = 1; j <= rows; j++) {
                    System.out.print("*");
                }
            } else {
                // for rows except first and last
                System.out.print("*"); // left boundary star

                for (int j = 1; j <= rows - 2; j++) {  // hollow spaces, where number of spaces == number of stars per row - 2, as 1 star form boundary for each side
                    System.out.print(" ");
                }

                System.out.print("*"); // right boudary star
            }

            space--;
            System.out.println();
        }
    }

}
