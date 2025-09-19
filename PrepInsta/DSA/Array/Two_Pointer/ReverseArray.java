package PrepInsta.DSA.Array.Two_Pointer;

import java.util.Arrays;
import java.util.Scanner;

public class ReverseArray
{
    //In this method original array reference is fight
    static void reverseArray(int[] arr)
    {
        int l = 0, r = arr.length - 1;
        while(l <= r)
        {
            int temp = arr[l];
            arr[l] = arr[r];
            arr[r] = temp;
            l++;
            r--;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int size = sc.nextInt();
        int[] arr = new int[size];
        for(int i = 0; i < size; i++)
        {
            arr[i] = sc.nextInt();
        }

        reverseArray(arr);
        System.out.println(Arrays.toString(arr));   //as array is non-primitive data type so it is passed by reference(original array reference is passed) so there will be changes in original array
    }
}
