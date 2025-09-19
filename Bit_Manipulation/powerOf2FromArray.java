package Bit_Manipulation;

import java.util.Scanner;

public class powerOf2FromArray
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        int[] arr = new int[N];

        for(int i = 0; i < N; i++)
        {
            arr[i] = sc.nextInt();
        }

        int count = 0;
        for(int i = 0; i < N; i++)
        {
            if(isPowerOf2(arr[i]))
            {
                System.out.print(arr[i] + " ");
                count++;
            }
        }
        System.out.println("\n" + count);
    }

    static boolean isPowerOf2(int n)
    {
        return n > 0 && (n & n-1) == 0;
    }
}
