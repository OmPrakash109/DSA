package Algorithms;
//Used to find prime numbers from 1 to N

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Sieve_Of_Eratosthenes
{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        ArrayList<Integer> primes = new ArrayList<>();

        primes = sieve(n);
        System.out.println(primes);
    }

    public static ArrayList<Integer> sieve(int n)
    {
        boolean[] arr = new boolean[n+1];

        for(int i = 2; i*i <= n; i++)    //in outer loop we check from 2 to sqrt of n, that's enough for checking prime
        {
            for(int j = i*i; j <=n; j+=i)   //Every time 'i' should start with i^2 as val < i^2 already checked & marked by lower prime numbers (as checked practically on paper by making array)

            {
                arr[j] = true;      //mark all 'j' indices as 'true' signifying as not prime.
            }
        }

        ArrayList<Integer> res = new ArrayList<>();
        for(int i = 2; i <= n; i++)
        {
            if(!arr[i]) //All false indices will be our Primes
            {
                res.add(i);
            }
        }
        return res;
    }

}
