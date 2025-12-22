package Conditionals;

import java.util.Scanner;

public class LeapYear  {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int year = sc.nextInt();
//        if (year % 4 == 0) {
//            if (year % 100 == 0) {
//                if (year % 400 == 0) {
//                    System.out.println("Lear year");
//                } else {
//                    System.out.println("Non Leap year");
//                }
//            } else {
//                System.out.println("Leap year");
//            }
//        } else {
//            System.out.println("Non Leap year");
//        }

//    //shorter version
//        if ((year % 4 == 0 && year % 100 != 0) || year % 400 == 0) {
//            System.out.println("Leap Year");
//        } else {
//            System.out.println("Non Leap-year");
//        }


       //using ternary operator
       String leapOrNot = ((year % 4 == 0 && year % 100 != 0) || year % 400 == 0) ? "Leap Year" : "Non Leap-year";
       System.out.println(leapOrNot);


    }
}
