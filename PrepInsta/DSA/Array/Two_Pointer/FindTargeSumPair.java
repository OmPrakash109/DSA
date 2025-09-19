package PrepInsta.DSA.Array.Two_Pointer;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Scanner;

//As the array is sorted we can use Two-pointer approach with TC - O(n) as well (but i used 2sum approach with Tc - O(n)
public class FindTargeSumPair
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
        int[] pair = findTargetSumPair(arr, target);

        System.out.println(Arrays.toString(pair));
    }

    public static int[] findTargetSumPair(int[] nums, int target)
    {
        HashMap<Integer, Integer> map = new HashMap<>();
        for(int i = 0; i < nums.length; i++)
        {
            int diff = target - nums[i];
            if(map.containsKey(diff))
            {
                return new int[]{map.get(diff),i};
            }
            else
            {
                map.put(nums[i], i);
            }
        }
        return new int[]{};
    }
}
