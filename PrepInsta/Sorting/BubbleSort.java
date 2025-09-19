package PrepInsta.Sorting;

import java.util.Arrays;

public class BubbleSort
{
    public static void main(String[] args) {
        int nums[] = {5,1,3,4,2};
        System.out.println("Before Sorting: " + Arrays.toString(nums));

        doBubbleSort(nums);
        //as array is non-primitive so it is pass by reference so if we changed order of original array in a method, it will be reflected wherever 'nums' is.
        System.out.println("After Sorting: " + Arrays.toString(nums));

    }

    public static void doBubbleSort(int[] nums)
    {
        int n = nums.length;

        for(int i = 0; i < n - 1; i++)
        {
            for(int j = 0; j < n - 1 - i; j++)
            {
                if(nums[j] > nums[j+1])
                {
                    int temp = nums[j];
                    nums[j] = nums[j+1];
                    nums[j+1] = temp;
                }
            }
        }
    }

}
