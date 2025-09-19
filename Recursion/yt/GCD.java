package Recursion.yt;

import java.util.Scanner;

public class GCD
{
    public static int gcd(int a, int b)
    {
        //base case
        if(a==0)
        {
            return b;
        }

        //recursive case
        return(gcd(b%a, a));


    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        System.out.println(gcd(a,b));
    }
}
