package PrepInsta.Recursion;

public class Factorial
{
    public static void main(String[] args)
    {
        int fact = 10;
        int res = calcFact(fact);
        System.out.println(res);
    }

    public static int calcFact(int n)
    {
        //edge case
        if(n <= 0) return -1;
        //base case
        if(n == 1 || n == 0) return 1;
        //recursive case
        return n * calcFact(n-1);
    }
}
