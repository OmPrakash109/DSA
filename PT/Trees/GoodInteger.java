package PT.Trees;

//An integer Z is a good integer is there exists 2 integers x and y such that x^3 + y^3 = Z

import java.util.Scanner;

public class GoodInteger
{
    public static void main(String[] args) {
    }

    public static int numOfGoodIntegers(int[] A, int N)
    {
        int count = 0;
        for(int num : A)
        {
            if(isCubicSumExist(num))
            {
                count++;
            }
        }
        return count;
    }

    public static boolean isCubicSumExist(int Z)
    {
        int l = 1, r = (int)Math.cbrt(Z);       //the possible numbers x and y will always be between 1 and cube root of Z then only x^3 + y^3 can be Z

        while(l <= r)
        {
            int curr = (int)Math.pow(l, 3) + (int)Math.pow(r, 3);

            if(curr == Z) return true;
            else if(curr < Z)
            {
                l++;
            }
            else        //curr > Z
            {
                r--;
            }
        }
        return false;
    }
}
