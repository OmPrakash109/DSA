package PrepInsta.DSA.Array.Two_Pointer;

import java.util.Arrays;
import java.util.Scanner;

public class RotateRightByK
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        for(int i = 0; i < arr.length; i++)
        {
            arr[i] = sc.nextInt();
        }

        int k = sc.nextInt();
        rotateArrRightByK(arr, k);
        System.out.println(Arrays.toString(arr));
    }

    public static void rotateArrRightByK(int[] nums, int k)
    {
        int len = nums.length;
        reverse(nums,0, len-1-k);
        reverse(nums, len-1, len-1);
        reverse(nums,0, len-1);
    }

    public static void reverse(int[] nums, int l, int r)
    {
        while(l <= r)
        {
            int temp = nums[l];
            nums[l] = nums[r];
            nums[r] = temp;

            l++;
            r--;
        }

    }
}
