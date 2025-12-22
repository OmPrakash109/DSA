package String;

import java.util.Scanner;
import java.util.Arrays;

public class SortString
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();
        char[] charArr = str.toCharArray();

        Arrays.sort(charArr);
        System.out.println(new String(charArr));

    }
}
