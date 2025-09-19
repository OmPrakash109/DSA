package Recursion.yt;

import java.util.Scanner;

public class Palindrome
{
    static boolean isPalindrome(String str, int index)
    {
        int len = str.length();
        //base case
        if(index >= len/2) return true;

        if(str.charAt(index) != str.charAt(len-1-index)) return false;
        return isPalindrome(str, index+1);

    }
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();
        System.out.println(isPalindrome(str, 0));
    }
}
