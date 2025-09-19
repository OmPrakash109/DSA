package Recursion.yt;

import java.util.Scanner;

public class ReverseAnArray_2P_2Var
{
    static void revArr(int[] arr, int l, int r)
    {
        if(l >= r) {     // For 2 pointer, while loop ke condition me likhte loop kab tak chalana hai, and RECURSION ke if(base condition) me likhte recursion kab rokna hai
            return;
        }
        //swap
        int temp = arr[l];
        arr[l] = arr[r];
        arr[r] = temp;

        revArr(arr, l+1, r-1);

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
        revArr(arr, 0, size-1);

        for(int i = 0; i < size; i++)
        {
            System.out.print(arr[i] + " ");
        }
    }
}
