package Conditionals;

import java.util.Scanner;

public class AlphabetOrDigit2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter an Alphanumeric word: ");
        String str = sc.nextLine();
        int noOfCh = 0;
        int noOfDig = 0;
        for(int i = 0; i < str.length(); i++) {
            int asciiOfCh = str.charAt(i);
            if ((asciiOfCh >= 65 && asciiOfCh <= 90) || (asciiOfCh >= 97 && asciiOfCh <= 122)) {
                noOfCh++;
            } else {
                noOfDig++;
            }
        }
        System.out.println("Number of alphabets in the entered string: " + noOfCh);
        System.out.println("Number of digits in the entered string: " + noOfDig);
    }
}
