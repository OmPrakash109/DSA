package Dynamic_Programming;

/*
Fractional Knapsack - Greedy Approach- We calculated profit per unit and found max value

0/1 Knapsack - DP Approach - we either choose entirely or ignore entirely (all or none).
This is a Maximum Optimization Question.

Observation from Table of 0/1 knapsack:

If i == 0 or j== 0: dp[i][j] = 0;
Until j < weight of curr element:
    dp[i][j] = dp[i-1][j]   //copying from top as it is

Else:
dp[i][j] = Math.max(dp[i-1][j], p[i] + dp[i-1][j-w[i]])
            ignore                  choose (current profit +    )
* */
import java.util.Scanner;

public class _01Knapsack
{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] p = new int[n];
        int[] w = new int[n];

        for(int i = 0; i < n; i++)
        {
            p[i] = sc.nextInt();
        }

        for(int i = 0; i < n; i++)
        {
            w[i] = sc.nextInt();
        }

        int k = sc.nextInt();
        int[][] dp = new int[n+1][k+1];
        for(int i = 0; i <= n ; i++)
        {
            for(int j = 0; j <= k; j++)
            {
                if(i==0 || j== 0) dp[i][j] = 0;
                else if(j < w[i-1])
                {
                    dp[i][j] = dp[i-1][j];
                }
                else {
                    dp[i][j] = Math.max(dp[i-1][j], p[i-1]+dp[i-1][j-w[i-1]]);
                }
            }
        }
        System.out.println(dp[n][k]);
    }
}
