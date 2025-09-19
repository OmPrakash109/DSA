package PrepInsta.DSA.Array.Sliding_Window;

import java.util.Scanner;

public class MinimumSubarrayLenWithSumEqualsTarget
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
        int minimumSubarrayLenWithSumTarget = findMinimumSubarray(arr, target);
        System.out.println(minimumSubarrayLenWithSumTarget);
    }

    public static int findMinimumSubarray(int[] nums, int target)
    {
        int l = 0, sum = 0, minLen = Integer.MAX_VALUE;
        for(int r = 0; r < nums.length; r++)
        {
            sum += nums[r];

            //First we check if sum exceeds target to ensure that the window is as small as possible before sum == target.
            while(sum > target) {
                sum -= nums[l];
                l++;
            }

            //Then after shrinking, we check is sum  == target so we don't miss shorter valid windows
            if(sum == target)
            {
                minLen = Math.min(minLen, r - l + 1);
            }
        }
        return minLen == Integer.MAX_VALUE ? -1 : minLen;   //if there is no subarray with sum == target then we return -1 instead of infinity else we return min subarray len
    }
}
