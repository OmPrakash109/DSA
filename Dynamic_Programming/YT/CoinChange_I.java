package Dynamic_Programming.YT;

/*
Optimal Approach - DP - Bottom-up - Tabulation - as in this question, we can start with smaller amount (0 and find min no. of coins to make amont = 0) and build up to bigger amount (8 and find min number of coins to make amount = 8).
*/

/*Logic for 1 + minCoinsForAmount[i-coins[j] - for e.g. If we have to find minumum number of coin to make amount(current) = 10 and we have current denomination = 2, then we will first take that denomination (we got 1 coin) and also we caulate min coins for left amount(i-coins[j]) i.e. we would do 1 (which is no. of current coin) + mininum number of coins to make amount = (current amount - current denomination = 10 - 2 = 8) Or simply we can say that, min coins to make amount 10 with denomination 2, we would do 1 + min no. of coins to make amount 8 (10-2).
The previous min no. of coins with amount (i - coins[j]) could have been made using any denominations that is not a concern for current iteration.
*/

import java.util.Arrays;
import java.util.Scanner;

public class CoinChange_I
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        String[] input = sc.nextLine().split(" ");
        int[] coins = new int[input.length];

        for(int i = 0; i < input.length; i++)
        {
            coins[i] = Integer.parseInt(input[i]);
        }

        int amount = sc.nextInt();

        int res = coinChange(coins, amount);
        System.out.println(res);
    }

    public static int coinChange(int[] coins, int amount) {
        int[] minCoinsForAmount = new int[amount+1];    //array size is 1 greater than amount so we can get last index = amount whose value would be minimum number of coins make the given amount.
        Arrays.fill(minCoinsForAmount, Integer.MAX_VALUE);      //initially, we filled the array with maximum value as we have to store the minimum values in it and also we can get to know at end whether we found min coins for amount or we have to return -1.
        minCoinsForAmount[0] = 0;   //it is logical that minimum number of coins to make amount 0 is 0, and this will act as base case, with the help of which we would found min coins for amount 1, and then one use to for amount 2 and so on and so forth till given amount value.

        for(int i = 1; i <= amount; i++)    //outer loop keeps track of amount from 1 to given value.
        {
            for(int j = 0; j < coins.length; j++)   //inner loop iterates through the denominations for each amount i but only after fulfilling below condition
            {
                if(coins[j] <= i && minCoinsForAmount[i-coins[j]] != Integer.MAX_VALUE)   //for amount i, we would consider only those denominations which are <= as it is impossible to form amount i with denomination value > i. Also we check before hand if left amount is not max inifity as we would be adding 1 into it which would cause int value overflow elsewise.
                {
                    minCoinsForAmount[i] = Math.min(minCoinsForAmount[i], 1 + minCoinsForAmount[i-coins[j]]);      //we set value of minimum number of coins to make amount i = MINIMUM of (minimum number of coins to make amount i) and (1 + minimum number of coins to make amount (i - curr denomination)) as it might be that as we move to bigger denominations (towards right), we may get smaller or larger number of min coins (for amount i with denomination coins[j])
                }
            }
        }

        // if(minCoinsForAmount[minCoinsForAmount.length - 1] == Integer.MAX_VALUE) return -1;

        // return minCoinsForAmount[minCoinsForAmount.length - 1];
        //these 2 lines can be written in single line as written below

        return (minCoinsForAmount[minCoinsForAmount.length - 1] == Integer.MAX_VALUE) ? -1 : minCoinsForAmount[minCoinsForAmount.length - 1];   //if at end min coins for given amount is still initialization value i.e. inifinity, means it was not updated with lower value even once, means it is not possible to make that amount with given denominations so return -1 otherwise return the min number of coins.
    }
}



/*
Why this solution is good ------

Correctness --
You fixed the overflow bug with the guard condition.
Base case (amount=0 → 0 coins) is handled.
Properly returns -1 if no combination is possible.

Optimal Approach --
Uses bottom-up DP (tabulation) → Time Complexity = O(amount × n) (where n = number of coins).
Space Complexity = O(amount) (can’t really be optimized much further without major tricks).
This is the standard optimal solution expected in interviews for Coin Change (LeetCode 322).

Readability --
Your comments are detailed and explain the intuition (1 + dp[i - coin] logic).
Code is easy to follow — exactly what interviewers want.

OA Suitability --
OAs (like Hackerrank, HirePro, etc.): Your code is perfectly fine — efficient enough even for the max constraints (amount ≤ 10^4, coins.length ≤ 12).
Worst case = 10^4 × 12 = 1.2 × 10^5 iterations → runs in milliseconds.

Interview Suitability --
In interviews, they test:
Understanding of problem → Your comments already show that you can explain the recurrence dp[i] = min(dp[i], 1 + dp[i - coin]).
Edge cases → You already handle amount=0, unreachable amounts, and overflow.

Variants → Sometimes they’ll ask for the number of ways instead of minimum coins. You should be ready to modify your DP for that.
So yes, your solution is interview-ready. You’d just need to verbally explain the recurrence and base cases when asked.

Bonus Tip (for interviews) --
If you want to impress:
Mention both approaches:
Top-Down (memoized recursion) – easy to explain, intuitive.
Bottom-Up (tabulation) – space/time efficient, what you coded.

If asked to optimize space further, you can explain why you can’t go below O(amount) (since you must store results for each sub-amount).
*/