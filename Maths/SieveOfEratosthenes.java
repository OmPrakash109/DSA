package Maths;

//print all prime numbers from 1 to N

import java.util.Scanner;

public class SieveOfEratosthenes {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        //treat elements as indexes
        boolean isPrime[] = new boolean[n+1];

        for(int i = 0; i < isPrime.length; i++)
        {
            isPrime[i] = true;
        }

        //removed even number logic
        for(int i = 4; i < isPrime.length; i+=2)
        {
            isPrime[i] = false;
        }

        isPrime[0] = false;
        isPrime[1] = false;

        for(int i = 3; i < isPrime.length; i+=2)
        {
            if(isPrime[i])
            {
                for(int j = i*i; j<isPrime.length; j+=i)
                {
                    isPrime[j] = false;
                }
            }
        }

        for(int i = 1; i <= n; i++)
        {
            if(isPrime[i]){
                System.out.println(i);
            }
        }
    }
}
