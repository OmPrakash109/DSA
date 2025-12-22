package Arrays;

/*
Optimal Approach:
For each index in array, the maximum subarray sum till that index is Maximum of (max subarray sum till i-1 index and max subarray sum till i-1 index + curr element)
- We initialize maxSum = Integer.MIN_VALUE and currSum = 0;
- so, for this we iterate through the array and keep track of current sum by adding current element in currSum | and if currSum == 0 then we store the current index, so that we can have start index of max sum subarray
- After that, we check if currSum is grater than maxSum, means current element will be part of max sum subarray, so we update maxSum = currSum | and also, we store the ans_start = start and ans_end = i, which is our start and end indices of curr max sum subarray
- Then at last, IMPORTANT step, if in current iteration, currSum is -ve, so we reinitialize sum to 0. As "We do not carry any -ves into our future"
*/

import java.util.Scanner;

public class MaximumSubarraySumNTheSubarray_Kadanes_Algorithm
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        for(int i = 0; i < n; i++)      //DON'T FORGET TO TAKE ARRAY INPUT
        {
            arr[i] = sc.nextInt();
        }

        int maxSum = findMaxSubArraySumAndPrintSubArray(arr);
        System.out.println(maxSum);
    }

    public static int findMaxSubArraySumAndPrintSubArray(int[] arr)
    {
        int currSum = 0, maxSum = Integer.MIN_VALUE;
        int start = -1, ans_start = -1, ans_end = -1;       //these 3 variables to keep track of start and end index of max sum subarray, start stores the start index of every potential max sum subarray, if we get new maxSum, then ans_start will have this 'start' and ans_end will have the current element index 'i' which is end of potential max sum subarray

        for(int i = 0; i < arr.length; i++)
        {
            if(currSum == 0) start = i;

            currSum += arr[i];      //add curr element value to currSum to check further whether it will lead to increment in sum or not

            if(currSum > maxSum)
            {
                maxSum = currSum;       //updating maxSum everytime we get currSum, bigger than maxSum, means if we got subarray with greater sum, then we update maxSum with that greater sum
                ans_start = start;      //ans also stores the new start and end index of current max sum subarray(which is a potential max sum subarray)
                ans_end = i;
            }

            //IMP
            if(currSum < 0)     //cut out -ve and restart
            {
                currSum = 0;        //if subarray sum till current element is -ve means it would only reduce the value of max sum if we carry it forward, so reinitialize currSum = 0.
            }
        }

        for(int i = ans_start; i <= ans_end; i++)       //printing the max sum subarray
        {
            System.out.print(arr[i] + " ");
        }
        System.out.println();

        return maxSum;      //also returning maxsum     -     though in q, we can be asked to either return maxSum or print max sum subarray
    }
}


// 3 -1 2 4 -2 1