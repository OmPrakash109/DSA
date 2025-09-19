package Recursion;

public class PowerOfThree
{
    public static boolean isPowerOfThree(int n)
    {
        //base case
        if(n <= 0)
        {
            return false;
        }

        if(n == 1)
        {
            return true;
        }

        //recursive case
        if(n % 3 != 0)
        {
            //It is not a perfect power of 3
            return false;
        }

        return isPowerOfThree(n/3);

        //27 --> 27/3 (9) --> 9/3 (3) --> 3/3 --> 1
    }

    public static void main(String[] args)
    {
        int n = 27;
        System.out.println(isPowerOfThree(n) ? "Yes" : "No");
    }
}


//3^-5 = 0.0001
//3^0 = 1
//3^1 = 3
//3^2 = 9
//1 3 9 27 81 ....
