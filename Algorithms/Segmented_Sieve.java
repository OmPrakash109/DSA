package Algorithms;

import java.util.Scanner;
import java.util.ArrayList;

public class Segmented_Sieve
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        int L = sc.nextInt();
        int R = sc.nextInt();
        //First find all the primes from 2 to sqrt(R) using 'sieve of eratosthenes logic' & store in ArrayList<>
        ArrayList<Integer> primes = sieve((int)Math.sqrt(R));   //explicitly converted type to (int) as Math.sqrt() returns 'double' value and here we need to pass 'int' value;

        //Then calculate all the primes in the segment L to R using 'segmented sieve core logic' and store the result in ArrayList<>
        ArrayList<Integer> res = segmented(primes, L, R);
        System.out.println(res);
    }

    //Sieve of Eratosthenes
    public static ArrayList<Integer> sieve(int n)
    {
        boolean[] arr = new boolean[n+1];
        ArrayList<Integer> primes = new ArrayList<>();

        for(int i = 2; i*i <= n; i++)
        {
            for(int j = i*i; j <=n; j += i)
            {
                arr[j] = true;  //mark all 'j' indices as 'true' signifying as not prime.
            }
        }

        for(int i = 2; i <= n; i++)
        {
            if(arr[i] == false) primes.add(i);  //All false indices will be our Primes
        }
        return primes;
    }

    //Segmented Sieve Core logic
    public static ArrayList<Integer> segmented(ArrayList<Integer> primes, int L, int R)
    {
        boolean[] arr = new boolean[R-L+1];
        ArrayList<Integer> res = new ArrayList<>();

        for(int p : primes)
        {
            //finding First Multiple(FM) of 'p' so as to initialize the inner loop variable, like in sieve of eratosthenes, we initialize it with i*i but in segmented sieve, it will be maximum of i*i or whatever first multiple of 'p' we get.
            int FM = Math.max(p*p, (int)Math.ceil((double)L/p)*p);    //inner (double) conversion  converts L to double before division, preserving the decimal value for Math.ceil() and outer (int) conversion is because Math.ceil() returns double value and we have to store result in an 'int' variable.

            for(int j = FM; j <= R; j += p) //j will increase by 'p' in each iteration as j should be multiple of current number
            {
                arr[j-L] = true;    //adjusting the index with logic, according to actual index of arr, which currently represents the index as L to R for understanding.
            }
        }

        //All false indices + L will be our primes
        for(int i = 0; i < (R-L+1); i++)    //In 'segmented' logic's last for loop, we initiate i with 0 as it won't be technically 0th index as we'll adjust the index with logic.
        {
            if(!arr[i] && i+L > 1) res.add(i+L);    //Here also, All -ve indices will be our Prime and Also alongside, index+L should be greater than 1 to be prime.
        }
        return res;
    }
}
