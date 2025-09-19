package Algorithms;

import java.util.Scanner;

public class DecimalToBinary
{
    static int res = 0;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        bin(n);
        System.out.println(res);
    }

    public static void bin(int n)
    {
        //base case
        if(n==0) return;

        //recursive case
        bin(n/2);
        res = res * 10 + (n%2);
    }
}
