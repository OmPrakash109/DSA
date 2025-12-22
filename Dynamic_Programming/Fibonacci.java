package Dynamic_Programming;

//using memoization: top-down approach

import java.util.Arrays;
import java.util.Scanner;

public class Fibonacci
{
    static int[] dp;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        dp = new int[n+1];  //size = n+1 as we consider n as index of fibonacci series so it'll start from 0 and go till n(including n)
        Arrays.fill(dp, -1);

        int res = fib(n);
        System.out.println(res);
    }

    public static int fib(int n)
    {
        if(dp[n] != -1) //THIS IS THE MOST IMPORTANT PART, IF A VALUE IS ALREADY CALCULATED, DIRECTLY RETURN IT - fib(n) already calculated and stored in memory so directly extract from memory instead of splitting in fib(n-1) and fib(n-2)
        {
            return dp[n];   //memoization technique
        }

        if(n <= 1)
        {
            dp[n] = n;
        }
        else {
            dp[n] = fib(n-1) + fib(n-2);

        }
        return dp[n];   //as default return statement
    }
}
