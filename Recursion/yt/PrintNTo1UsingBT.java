package Recursion.yt;

import java.util.Scanner;

public class PrintNTo1UsingBT
{
    public static void print(int i, int N)
    {
        //base case
        if(i > N)
        {
            return;
        }
        print(i+1, N);
        System.out.println(i);
    }

    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        print(1, N);
    }
}
