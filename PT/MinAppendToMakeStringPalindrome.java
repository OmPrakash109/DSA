package PT;

//logic similar to common prefix but we take substring towards end

import java.util.Scanner;

public class MinAppendToMakeStringPalindrome
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();
        String appendString = calcMinStringToAppend(str);
        System.out.println(appendString);

    }

    public static String calcMinStringToAppend(String str)
    {
        if(isPalindrome(str)) return "";

        for(int i = 1; i < str.length(); i++)
        {
            if(isPalindrome(str.substring(i, str.length())))
            {
                StringBuilder sb1 = new StringBuilder(str);
                StringBuilder sb2 = new StringBuilder(str.substring(i, str.length()));
                sb1.append(sb2.reverse());
                return sb1.toString();
            }
        }
        return "";
    }

    public static boolean isPalindrome(String str)
    {
        int l = 0, r = str.length() - 1;
        while(l <= r)
        {
            if(str.charAt(l) != str.charAt(r)) return false;
            l++;
            r--;
        }
        return true;
    }
}
