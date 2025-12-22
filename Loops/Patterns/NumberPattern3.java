package Loops.Patterns;

//import java.util.Scanner;
//
//public class NumberPattern3 {
//    public static void main(String[] args) {
//        Scanner sc = new Scanner(System.in);
//        int row = sc.nextInt();
//        int copyOfRow = row;
//
//        for (int i = 1; i <= row; i++) {
//            for (int j = 1; j <= i; j++) {
//                System.out.print(copyOfRow);
//            }
//            copyOfRow--;
//            System.out.println();
//        }
//    }
//}


import java.util.Scanner;

public class NumberPattern3 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int row = sc.nextInt();
        int copyOfRow = row;
        for (int i = 1; i <= row; i++) {   //outer loop for row
            for (int j = 1; j <= i; j++) { //here we are using inner loop variable as position holder and using copy of row as value of those positions
                System.out.print(row - i + 1);
            }
            System.out.println();
        }
    }
}
