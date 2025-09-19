package Recursion.yt;

import java.util.Scanner;

public class SumOfFirstN_ParameterizedRecursion
{
    static void calcSum(int i, int sum)
    {
        if(i < 1)
        {
            System.out.println(sum);
            return;
        }
        calcSum(i-1, sum+i); // as we are doing operation through parameters, so it is parameterized recursion
    }

    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        calcSum(num, 0);
    }
}
