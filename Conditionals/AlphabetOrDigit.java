package Conditionals;

import java.util.Scanner;

public class AlphabetOrDigit {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        char ch = sc.next().charAt(0);
        int intOfCh = ch;    // ASCII values : [a-z:97-122, A-Z:65-90]
        if ((intOfCh >= 65 && intOfCh <= 90) || (intOfCh >= 97 && intOfCh <= 122)) {
            System.out.println("It's a Character");
        } else {
            System.out.println("It's a digit.");
        }
    }
}


