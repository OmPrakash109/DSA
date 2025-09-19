package PrepInsta.DSA.Array;

import java.util.Scanner;

public class TimeComplexity
{
    static void intro()
    {
        System.out.println("hey i am java");
        System.out.println("i am good in development");
    }

    //here we are not using input size so loop will run fixed number of times so O(1) tc
    static void natural()
    {
        for(int i = 1; i <= 20; i++)
        {
            System.out.print(i + " ");
        }
    }

    static void even(int n)
    {
        //here this loop will run n times and this depends on input size
        // that's why tc = O(n)
        for(int i = 1; i <= n; i++)
        {
            if(i % 2 == 0)
            {
                System.out.print(i + " ");
            }
        }
    }

    static void table(int n)
    {
        //the time complexity of below nested loop will be O(n) as only outer loop depends on input size
        //while internal loop is having fixed number of iterations which means TC - O(n*10) = O(n)
        for(int i = 0; i <= n; i++)
        {
            for(int j = 1; j <= 10; j++)
            {
                System.out.print(i*j + " ");
            }
            System.out.println();
        }
    }
    public static void main(String[] args)
    {
//        //fixed number of lines of code to execute :
//        // so TC - O(1) - constant time complexity
//        intro();
//        System.out.println();
//
//        natural();
//        System.out.println();
//
        Scanner sc = new Scanner(System.in);
//        System.out.println("Enter the size of n to print even numbers");
//        int n = sc.nextInt();
//        even(n);
//        System.out.println();
//
        int n = sc.nextInt();
        table(n);
    }
}
