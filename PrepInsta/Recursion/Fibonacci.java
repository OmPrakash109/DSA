package PrepInsta.Recursion;

public class Fibonacci
{
    public static void main(String[] args)
    {
        int n = 3;
        int res = fibonacci(n);
        System.out.println(res);
    }

    public static int fibonacci(int n)
    {
        //base case
        if(n == 0) return 0;
        if(n == 1) return 1;

        //recursive case
        return fibonacci(n-1) + fibonacci(n-2);
    }
}
