package Dynamic_Programming;
//This is a minimum optimization question
//Minimum step to reach from n to 1 pertaining to 3 cond
public class FindMinSteps
{
    public static void main(String[] args) {
        int n = 9;
        int res = ways(n);
        System.out.println(res);
    }
    public static int ways(int n)
    {
        int[] dp = new int[n+1];
        dp[1] = 0;  //if n is already 1 then we don't need any number of step to reach to 1
        for(int i = 2; i <= n; i++)
        {
            int step = 1 + dp[i-1]; //choice: n-1

            if(i%2==0)
            {
                step = Math.min(step,1+dp[i/2]);
            }
            if(i%3==0)
            {
                step = Math.min(step, 1+dp[i/3]);
            }
            dp[i] = step;
        }
        return dp[n];
    }
}
