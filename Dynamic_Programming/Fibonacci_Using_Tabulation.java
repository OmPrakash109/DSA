package Dynamic_Programming;

//This is more efficient.
//Tabulation - as bottom-up, so no need of recursion

import java.util.Scanner;

public class Fibonacci_Using_Tabulation
{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int res = fib(n);
        System.out.println(res);
    }

    public static int fib(int n)
    {
        int[] dp = new int[n+1];
        dp[0]=0;
        dp[1]=1;
        for(int i = 2; i <= n; i++)
        {
            dp[n] = dp[n-1]+dp[n-2];
        }

        return dp[n];
    }
}
