import java.util.Scanner;

public class Time_Complexity
{
    public static void main(String[] args)
    {
        Scanner in = new Scanner(System.in); // O(1)
        int n = in.nextInt(); // O(1)
        System.out.println("Hello"); // O(1)

        int a = 1; // O(1)
        int b = 5; // O(1)

        // Operations - n, TC - O(n)
        for(int i=1; i<=n; i++)
        {
            System.out.println("Hello");
        }

        // Operations - 2*n, TC - O(n)
        for(int i=1; i<=2*n; i++)
        {
            System.out.println("Hello");
        }

        // Operations - (n-1), TC - O(n)
        for(int i=1; i<=(n-1); i++)
        {
            System.out.println("Hello");
        }

        // Operations - (n-2), TC - O(n)
        for(int i=n-2; i>=1; i--)
        {
            System.out.println("Hello");
        }

        // Operations - 5*n+15, TC - O(n)
        for(int i=1; i<=5*n+15; i++)
        {
            System.out.println("Hello");
        }

        // Operations - n/2, TC - O(n)
        for(int i=1; i<=n/2; i++) {
            System.out.println("Hello");
        }


        // Operations - n/2, TC - O(n)
        for(int i=1; i<=n; i=i+2)
        {
            System.out.println("Hello");
        }

        // Operations - log n(Base 2), TC - O(log n (base 2))
        for(int i=1; i<=n; i=i*2)
        {
            System.out.println("Hello");
        }

        // Operations - n/3, TC - O(n)
        for(int i=1; i<=n; i=i+3)
        {
            System.out.println("Hello");
        }

        // Operations - log n(Base 3), TC - O(log n (base 3))
        for(int i=1; i<=n; i=i*3)
        {
            System.out.println("Hello");
        }

        // Operations - n, TC - O(n)
        for(int i=1; i<=n; i++)
        {
            System.out.println("Hello");
        }

        // Operations - n, TC - O(n)
        for(int j=1; j<=n; j++)
        {
            System.out.println("Hello");
        }

        // Operations - n*n, TC - O(n*n)
        for(int k=1; k<=n*n; k++)
        {
            System.out.println("Hello");
        }

        // Total operations - n*n, TC - O(n*n)
        for(int i=1; i<=n; i++) // operations - n
        {
            for(int j=1; j<=n; j++) // operations - n
            {
                System.out.println("hello");
            }
        }

        // Operations - log n, TC - O(log n)
        for(int j=1; j<=n; j=j*2) // log n times
        {
            System.out.println("Hello");
        }

        // Operations - n, Tc - O(n)
        for(int i=1; i<=n; i++) // n times
        {

        }

        // Operations - n log n, TC - O(n log n)
        for(int i=1; i<=n; i++) // n times
        {
            for(int j=1; j<=n; j=j*2) // log n times
            {
                System.out.println("Hello");
            }
        }

        // Operations - n * log n, TC - O(n log n)
        for(int i=1; i<=n; i++) // n times
        {
            for(int j=n; j>=1; j=j/2) // log n time
            {
                System.out.println("Hello");
            }
        }

        // Total operations - n*n, TC - O(n*n)
        for(int i=1; i<=n; i++) // operations - n
        {
            for(int j=1; j<=n; j++) // operations - n
            {
                System.out.println("hello");
            }
        }

        // Operations - (log n)^2, TC - O((log n)^2)
        for(int i=1; i<=n; i=i*2) // log n times
        {
            for(int j=1; j<=n; j=j*2) // log n times
            {
                System.out.println("Hello");
            }
        }

        // Operations - n log n, TC - O(n log n)
        for(int i=1; i<=n; i=i*2) // log n times
        {
            for(int j=1; j<=n; j++) // n times
            {
                System.out.println("Hello");
            }
        }

        // Total operations - n*n*n, TC - O(n*n*n)
        for(int i=1; i<=n; i++) // operations - n
        {
            for(int j=1; j<=n; j++) // operations - n
            {
                for(int k=1; k<=n; k++) // operations - n
                {
                    System.out.println("hello");
                }
            }
        }

        // Total operations - n^4, Tc - O(n^4)
        for(int i=1; i<=n*n; i++) // operations - n*n
        {
            for(int j=1; j<=n*n; j++) // operations - n*n
            {
                System.out.println("hello");
            }
        }

        int m = in.nextInt();

        // Operations - n, TC - O(n)
        for(int i=1; i<=n; i++) // operations - n
        {
            System.out.println("hello");
        }

        // Operations - m, TC - O(m)
        for(int j=1; j<=m; j++) // operations - m
        {
            System.out.println("hello");
        }

        // Total operations - n*m, Tc - O(n*m)
        for(int i=1; i<=n; i++) // operations - n
        {
            for(int j=1; j<=m; j++) // operations - m
            {
                System.out.println("hello");
            }
        }


        // Operations - n, TC - O(n)
        for(int i=1; i<=n; i++) // operations - n
        {
            System.out.println("hello");
        }

        // Operations - m, TC - O(m)
        for(int j=1; j<=m; j++) // operations - m
        {
            System.out.println("hello");
        }


        long sum = (n * (n + 1))/2l; // O(1)

        System.out.println(sum); // O(1)




    }
}

// O(1) < O(log n) < O(n) < O(n log n) < O(n ^ 2) < O(n ^ 3) < O(n ^ 4)

// Overall TC - O(max(n, m)) ~ O(n + m)

// Rule 1 - Maximum of all parts we have written
// Rule 2 - TC does not depend upon constant

//time complexity will be dominated by higher time complexity is lower is there is addition
