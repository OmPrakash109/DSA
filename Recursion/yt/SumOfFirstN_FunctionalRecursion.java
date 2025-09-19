package Recursion.yt;

import java.util.Scanner;

public class SumOfFirstN_FunctionalRecursion
{
    static int calcSum(int num)
    {
        //base case
        if(num == 0) return 0;

        return num + calcSum(num-1);
    }
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        System.out.println(calcSum(num));
    }
}
