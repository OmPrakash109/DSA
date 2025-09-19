package Recursion;

public class RecursionBasics
{
    //Print numbers from N to 1
    //n = 5 ( 5 -> 4 -> 3 -> 2 -> 1 -> 0)
    public static void print(int n)
    {
        //base case
        if(n == 0)
        {
            return;
        }
        System.out.println(n);
        print(n-1); // recursive case
//        System.out.println(n);
    }

    public static void main(String[] args) {

        int n = 5;
        print(n);
        //print n = 3 OUTPUT --> 321123 (recursion)
    }
}
