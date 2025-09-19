package Strings_prev.Beginner;

//It can better be done using frequency array or even more optimized with map

import java.util.Scanner;

public class MaxOccuredCh
{
    public static char calcMaxCh(String str)
    {
        int len = str.length();
        int maxCount = 0;
        int count;
        char resultCh = ' ';
        for(int i = 0; i < len; i++) {
            count = 0;
            for (int j = 0; j < len; j++) {
                if (str.charAt(i) == str.charAt(j)) {
                    count++;
                }
            }
            if (count > maxCount) {
                maxCount = count;
                resultCh = str.charAt(i);
            }
        }
        return resultCh;
    }

    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();

        char result = calcMaxCh(str);
        System.out.println(result);
    }
}
