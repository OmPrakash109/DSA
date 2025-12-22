package Loops.Patterns;
// // This diamond pattern logic works only for diamond with odd number of rows


import java.util.Scanner;
public class Diamond1_StarIncBy1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int row = sc.nextInt();
        int upper = row/2 + 1;
        int lower = row - upper;
        int upperSpace = upper - 1;
        int upperStar = 1;
        int lowerSpace = 1;
        int lowerStar = lower;
        for (int i = 1; i <= upper; i++) {
            for (int j = 1; j <= upperSpace; j++) {
                System.out.print(" ");
            }
            for (int j = 1; j <= upperStar; j++) {
                System.out.print("* ");
            }
            System.out.println();
            upperSpace--;
            upperStar++;
        }
        for(int i = 1; i <= lower; i++) {
            for (int j = 1; j <= lowerSpace; j++) {
                System.out.print(" ");
            }
            for (int j = lowerStar; j >=1; j--) {
                System.out.print("* ");
            }
            System.out.println();
            lowerSpace++;
            lowerStar--;
        }
    }
}



