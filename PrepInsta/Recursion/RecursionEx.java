package PrepInsta.Recursion;

public class RecursionEx
{
    public static void main(String[] args)
    {
        printNum(1);
    }

    public static void printNum(int n)
    {
        //base case
        if(n == 10)
        {
            System.out.println(n);
            return;
        }

        System.out.println(n);
        //recursive case
        printNum(n+1);
    }


}
