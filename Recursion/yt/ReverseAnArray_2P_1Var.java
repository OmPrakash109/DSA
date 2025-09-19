package Recursion.yt;

import java.util.Scanner;

public class ReverseAnArray_2P_1Var
{
    static void revArr(int[] arr, int i)
    {
        int len = arr.length;

        if(i >= len/2) return;

        int temp = arr[i];
        arr[i] = arr[len-1-i];
        arr[len-1-i] = temp;

        revArr(arr, i+1);
    }
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        int size = sc.nextInt();
        int[] arr = new int[size];
        for(int i = 0; i < size; i++)
        {
            arr[i] = sc.nextInt();
        }

        revArr(arr, 0);
        for(int i = 0; i < size; i++)
        {
            System.out.print(arr[i] + " ");
        }
    }
}
