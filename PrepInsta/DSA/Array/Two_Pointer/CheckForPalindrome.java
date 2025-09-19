package PrepInsta.DSA.Array.Two_Pointer;

import java.util.Scanner;

public class CheckForPalindrome
{
    static boolean isPalindrome(String str)
    {
        str = str.toLowerCase().replaceAll(" ", ""); //handle the cases and extra white space
        int l = 0, r = str.length() - 1;
        while(l <= r)
        {
            if(str.charAt(l) != str.charAt(r))
            {
                return false;
            }
            l++;
            r--;
        }
        return true;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();
        boolean result = isPalindrome(str);
        System.out.println(result);
    }
}
