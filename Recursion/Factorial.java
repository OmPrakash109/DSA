package Recursion;

public class Factorial
{
    //5! = 5 * 4!
    //4! = 4 * 3!
    //3! = 3 * 2!
    //2! = 2 * 1!
    //1! = 1        
    public static long factorial(int n)
    {
        //base case
        if (n <= 1)
        {
            return 1;
        }

        //recursive case
        long answer = n * factorial(n - 1);
        return answer;
    }

    public static void main(String[] args)
    {
        int n = 5;
        System.out.println(factorial(n));
    }
}
