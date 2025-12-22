package Arrays.Prefix_Sum;

/*
index:      0  1  2  3  4
nums array: 2  1  3  4  5
perfixSum:  2  3  6  10 15


put 0th index as it is and for i -> n-1     //as 0th index of prefixSum will be 0th element itself
            prefixSum[i] = prefixSum[i-1] + nums[i];

*/

import java.util.Scanner;
import java.util.Arrays;

public class PrefixSumImpl
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        String[] input = sc.nextLine().split(" ");
        int[] arr = new int[input.length];
        for(int i = 0; i < input.length; i++)
        {
            arr[i] = Integer.parseInt(input[i]);
        }

        int[] prefixSum = calcPrefixSum(arr);
        System.out.println(Arrays.toString(prefixSum));

    }

    public static int[] calcPrefixSum(int[] arr)
    {
//        int[] prefixSum = new int[arr.length];      //0th index of prefixSum will be 0th element itself
//        prefixSum[0] = arr[0];
//        for(int i = 1; i < arr.length; i++)
//        {
//            prefixSum[i] = prefixSum[i-1] + arr[i];
//        }
//
//        return prefixSum;

        //calculating prefix sum in the given array itself
        for(int i = 1; i < arr.length; i++) //started from 1, as arr's 0th index will be prefix sum value for 0th index already
        {
            arr[i] = arr[i-1] + arr[i];     //or arr[i] += arr[i-1];
        }
        return arr;
    }
}
