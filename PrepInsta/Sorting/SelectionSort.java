package PrepInsta.Sorting;

import java.util.Arrays;

public class SelectionSort
{
    public static void main(String[] args) {
        int nums[] = {5,1,3,4,2};
        System.out.println("Before Sorting: " + Arrays.toString(nums));

        doSelectionSort(nums);
        //as array is non-primitive so it is pass by reference so if we changed order of original array in a method, it will be reflected wherever 'nums' is.
        System.out.println("After Sorting: " + Arrays.toString(nums));
    }

    public static void doSelectionSort(int[] nums)
    {
        int n = nums.length;
        for(int i = 0; i < n - 1; i++)
        {
            int minIndex = i;
            for(int j = i+1; j < n; j++)
            {
                if(nums[j] < nums[minIndex])
                {
                    minIndex = j;
                }
            }
            int temp = nums[i];
            nums[i] = nums[minIndex];
            nums[minIndex] = temp;
        }
    }
}
