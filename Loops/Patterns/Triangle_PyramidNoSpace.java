package Loops.Patterns;

//                  *
//                 ***
//                *****


import java.util.Scanner;

public class Triangle_PyramidNoSpace {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int rows = sc.nextInt();

        int space = rows - 1;
        int star = 1;

        for (int i = 1; i <= rows; i++) {

            //space
            for (int j = 1; j <= space; j++) {
                System.out.print(" ");
            }

            //star
            for (int j = 1; j <= star; j++) {
                System.out.print("*");
            }

            space--;
            star += 2;
            System.out.println();
        }


    }
}
