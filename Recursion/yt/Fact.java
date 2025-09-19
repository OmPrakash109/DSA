package Recursion.yt;

public class Fact
{
    public static int fact(int n)
    {
        //base case
        if(n==0 || n==1)
        {
            return 1;
        }

        //recursive case
        return n * fact(n-1);
    }
    public static void main(String[] args) {
        int n = 5;
        System.out.println(fact(n));
    }
}
