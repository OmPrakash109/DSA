package PrepInsta.Strings;

//atoi - ASCII to Integer - function that converts a string representation of a number into an integer

import java.util.Scanner;

public class StringToInteger {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();
        int num = myAtoi(str);
        System.out.println(num);
    }

    public static int myAtoi(String s) {
        //s1: ignoring whitespaces
        s = s.trim();   //IMPORTANT - update string s after trim() as String is immutabel in java ans s.trim() returns new string so we have to place this inside original string 's'.

        if (s.length() == 0) return 0;   //edge case

        int sign = 1;   //by default, consider sign to be +1 but handle case if first char is '+' so we can increment 'i' and don't parse '+' as digit
        //s2: checking sign

        int i = 0;
        if (s.charAt(i) == '-' || s.charAt(i) == '+')    //important to check for both '-' and '+' sign as we have to increase i in both case so our code don't parse them as numbers
        {
            sign = s.charAt(i) == '-' ? -1 : 1;
            i++;
        }

        //s3: reading the integer
        int num = 0;    //initialized num with 0, it also covers case when 's' doesn't start with Letter character, so control won't go inside while loop and result num would be 0.
        while (i < s.length() && Character.isDigit(s.charAt(i))) {
            int digit = s.charAt(i) - '0';

            //s4: checking if num will overflow if we multiply it with 10 in next line, then it'll cause integer overflow, so here we do step 4 and return max or min value based on sign which acts as rounding num in case it goes beyong 32-bit signed integer range
            if (num > Integer.MAX_VALUE / 10 || (num == Integer.MAX_VALUE / 10 && digit > Integer.MAX_VALUE % 10))   //IMPORTANT - if num is greater than MAX/10 then it will definitely overflow wne multiplied by 10, and if num is equal to MAX/10 and digit to be added is greater than last digit of MAX then also it will overflow when x 10. It works symetrically for -ve numbers as we return MIN value;
            {
                return sign == 1 ? Integer.MAX_VALUE : Integer.MIN_VALUE;
            }

            num = num * 10 + digit;
            i++;
        }

        return num * sign;    //if num wouldn't overflow, return it after multiplying with sign
    }
}