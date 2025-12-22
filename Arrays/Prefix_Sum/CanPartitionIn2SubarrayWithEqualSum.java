package Arrays.Prefix_Sum;

/*
Question - Equal Partition Sum Or as class name

Optimal Approach - Running Prefix Sum + totalSum(Space optimized approach - SC- O(1), TC - O(n))
- Calculate the totalSum of the array
- Iterate through the array and in each iteration check:
    - first set leftSum += arr[i]
    - then calculate rightSum = totalSum - leftSum
    - if leftSum == rightSum, then return true
    - else return false at end

Very similar to pivot index finding, as both are Prefix Sum Running Sum Problem(as both given sense to use Postfix Array)
BUT MAJOR DIFFERENCE FROM PIVOT INDEX IF, THERE WE FIRST CALCULATE rightSum = totalSum - nums[i] - leftSum, then we do leftSum += arr[i]
AND HERE, WE first do leftSum += arr[i] as we have to check if two subarrays have equal sum or not, and here we don't subtract nums[i] as we are not searching for pivot index as pivot index don't contribute to sum to we subtract there.

This is spot on.
In pivot index, the pivot itself does not belong to either subarray (we remove it from total).
In equal sum partition, we’re checking whether we can split including the current element into the left part. That’s why the update order flips. ✅

“This is a classic prefix sum / running sum problem. The brute force is to compute prefix and postfix arrays and compare. But since we only need the running sums as we iterate, we can optimize the space to O(1) by maintaining a running prefix sum and using the total sum to derive the right sum.”



Approach(SC - O(n), TC - O(n))- Prefix Sum with Postfix Sum
Similar to Pivot index finding question, but here instead of searching of index such that prefixSum[i] == postfixSum[i],
Here, in this question, we are not asked about pivot but whether we can partition array into 2 part such that both part have equal sum
So here, what we can do is, we can calculate prefixSum array and postfixSum array and check if,
prefixSum[i] == postfixSum[i+1]
as with this, prefixSum[i] will say the sum of one subarray (as it says sum till curr index of the subarray from 0th index) and postfixSum[i+1] will say the sum of rest part of the array(as it says sum from curr index till last index of the array OR it given sum from end of the array till curr element).
If we get them equal at any point, means we can partition array into 2 subarrays of equal sum.

           0  1  2  3  4  5
array:     5  3  2  6  3  1
prefixSum: 5  8  10 16 19 20
suffixSum: 20 15 12 10  4  1

as we can see that, if prefixSum[i] == postfixSum[i+1], then the array can be partitioned into two subarrays such that their sum are equal
or more formally, the prefix sum of a part of the array is equal to the suffix sum of rest of the array.
*/

import java.util.Scanner;
import java.util.Arrays;

public class CanPartitionIn2SubarrayWithEqualSum
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        int[] arr = new int[sc.nextInt()];
        for(int i = 0; i < arr.length; i++)
        {
            arr[i] = sc.nextInt();
        }

        boolean result = canPartition(arr);
        System.out.println(result);
    }

    public static boolean canPartition(int[] arr)
    {
        //Prefix Sum Running Sum approach - space optimized O(1) SC
        int totalSum = 0;
        for(int i  : arr)
        {
            totalSum += i;
        }

        int leftSum = 0, rightSum = 0;
        for(int i = 0; i < arr.length; i++)
        {
            leftSum += arr[i];
            rightSum = totalSum - leftSum;

            if(leftSum == rightSum)
            {
                return true;
            }
        }

        return false;

        /*
        array: 5 3 2 6 3 1, totalSum = 20
        i = 0, leftSum = 5, rightSum = 15
        i = 1, leftSum = 8, rightSum = 12
        i = 2, leftSum = 10, rightSum = 10, as leftSum == rightSum, so return false


        */





        ////PrefixSum and PostfixSum appraoch - not space optimized
//        int n = arr.length;
//
//        //prefixSum Array
//        int[] prefixSum = new int[n];
//        prefixSum[0] = arr[0];      //as in prefixSum array, 0th index is as it is from array
//
//        for(int i = 1; i < n; i++)
//        {
//            prefixSum[i] = prefixSum[i-1] + arr[i];
//        }
//
//
//        //postfixSum Array
//        int[] postfixSum = new int[n];
//        postfixSum[n-1] = arr[n-1];     //as in postfixSum array, last index is as it is from array
//
//        for(int i = n - 2; i >= 0; i--)
//        {
//            postfixSum[i] = postfixSum[i+1] + arr[i];
//        }
//
//        //now checking if required partitioning is possible or not
//        for(int i = 0; i < n-1; i++)
//        {
//            if(prefixSum[i] == postfixSum[i+1])
//            {
//                return true;
//            }
//        }
//        return false;



    }
}


