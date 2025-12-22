package Intro_to_lang_qs;

import java.util.Scanner;

public class Average_Percentage {
    public static void main(String[] ars) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number of subjects: ");
        int numOfSubs = sc.nextInt();

        int[]  marksArr = new int[numOfSubs];
        for (int i = 0; i < marksArr.length; i++) {
            marksArr[i] = sc.nextInt();
        }
        int totalMarks = 0;
        for (int i = 0; i < marksArr.length; i++) {
            totalMarks += marksArr[i];
        }
        System.out.println("Total Sum: " + totalMarks);

        double average = (double) totalMarks / numOfSubs;
        System.out.println("Average: " + Math.round(average * 100)/100.0);

        double percentage = ((double)totalMarks/(numOfSubs * 100)) * 100;
        System.out.println("Percentage: " + (double)Math.round(percentage * 100)/100 + "%");
    }
}
