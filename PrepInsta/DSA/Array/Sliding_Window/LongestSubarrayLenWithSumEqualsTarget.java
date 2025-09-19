package PrepInsta.DSA.Array.Sliding_Window;

//variable size sliding window

import java.util.Scanner;

public class LongestSubarrayLenWithSumEqualsTarget
{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        for(int i = 0; i < n; i++)
        {
            arr[i] = sc.nextInt();
        }

        int target = sc.nextInt();
        int longestSubarrayLenWithSumTarget = findLongestSubarray(arr, target);
        System.out.println(longestSubarrayLenWithSumTarget);
    }

    public static int findLongestSubarray(int[] arr, int target)
    {
        int l = 0, sum = 0, maxLen = 0;

        for(int r =0; r < arr.length; r++)
        {
            sum += arr[r];

            //First we check if sum exceeds target as we will shrink the window size if it does, as the only way to get back to the target is to remove elements from the left (as all numbers are positive)
            while(sum > target)
            {
                sum -= arr[l];
                l++;    //as in sliding window we keep moving forward from left to right
            }

            //Then we check if sum equals target and if it is, we store the max subarray len out of prev max subarray len or current subarray len
            if(sum == target)
            {
                maxLen = Math.max(maxLen, r - l + 1);
            }
        }
        return maxLen == 0 ? -1 : maxLen;   //if there is no subarry with target sum, we return -1 else maxLen
    }
}


/*
Ah, I see why that’s confusing —
at first glance, "for + while" often makes people think O(n²), but in the sliding window case, it’s still O(n).

Let’s break it down step-by-step.

Why It’s Not O(n²)
Take the positive numbers sliding window version:

java
Copy
Edit
for (int right = 0; right < arr.length; right++) {
    sum += arr[right];

    while (sum > target) {
        sum -= arr[left];
        left++;
    }
}
Key observation
The outer loop (right) moves from 0 → n-1 → runs n times.

The inner while loop (left++) does not reset for each right — it only moves forward through the array once in total.


*/
