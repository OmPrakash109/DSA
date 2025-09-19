package Strings_prev.Beginner;

import java.util.Scanner;

public class IndicesOfACh
{
    public static void indicesOfTarget(String str, char target)
    {
        int len = str.length();
        for(int i = 0; i < len; i++)
        {
            if(str.charAt(i) == target)
            {
                System.out.println(i);
            }
        }
    }
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();
        char target = sc.next().charAt(0);

        indicesOfTarget(str, target);
    }
}
