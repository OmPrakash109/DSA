package String;

import java.util.Scanner;

public class Palindrome
{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String str = sc.nextLine().toLowerCase().trim();

        System.out.println(isPalindrome(str));
    }

    public static boolean isPalindrome(String str)
    {
        StringBuilder revStr = new StringBuilder(str).reverse();
        return str.equals(revStr.toString());
    }
}
