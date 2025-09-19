package PrepInsta.DSA.Array.Sliding_Window;

//Fixed size sliding window problem

import java.util.Scanner;

public class MaxSumSubArrayOfK
{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        for(int i = 0; i < n; i++)
        {
            arr[i] = sc.nextInt();
        }

        int k = sc.nextInt();

        int maxSum = findMaxSubarraySumOfK(arr, k);
        System.out.println(maxSum);
    }

    public static int findMaxSubarraySumOfK(int[] arr, int k)
    {
        int n = arr.length;
        if(n < k)
        {
            System.out.println("Invalid Input: Size of array is less than k");
        }

        int windowSum = 0;   //windowSum to store the sum of the current window/current subarray of size k
        //S-1: calculate the sum of first k elements (window of size k)
        for(int i = 0; i < k; i++)
        {
            windowSum += arr[i];
        }

        int maxSum = windowSum; //initialize maxSum with first window sum

        //S-2: slide the window further, with each slide, add current element and remove first element of prev window
        for(int i = k; i < n; i++)
        {
            windowSum += arr[i] - arr[i-k]; //current window sum
            maxSum = Math.max(maxSum, windowSum);   //storing the max of current window sum and the prev max sum
        }
        return maxSum;
    }
}
