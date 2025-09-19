package Strings_prev.Intermediate;

import java.util.Scanner;

public class IndicesOfAString
{
    public static boolean match(String orgStr, String targetStr, int startIndex)
    {
        int orgStrLen = orgStr.length();
        int targetStrLen = targetStr.length();
        int i = 0;

        while(startIndex < orgStrLen && i < targetStrLen)
        {
            if(orgStr.charAt(startIndex) != targetStr.charAt(i))
            {
                return false;
            }
            startIndex++;
            i++;
        }
        return true;
    }
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();
        String targetStr = sc.nextLine();

        for(int i = 0; i < str.length(); i++)
        {
            if(match(str, targetStr, i))
            {
                System.out.println(i);
            }
        }
    }
}

//Sample Input-Output:

//This a code. This is Java code.
//This
//0
//13