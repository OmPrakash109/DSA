package Recursion.yt;

public class OneToN {

    public static void Recursion(int n)
    {
        //1 to N

        //base case
        if(n==0)
        {
            return;
        }

        //Recursive case
        Recursion(n-1);  //

        System.out.println(n); //


    }
    public static void main(String[] args) {
        int n = 5;
        Recursion(n);
    }
}
