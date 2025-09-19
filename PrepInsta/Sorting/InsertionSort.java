package PrepInsta.Sorting;

import java.util.Arrays;

public class InsertionSort
{
    public static void main(String[] args) {
        int nums[] = {5,1,3,4,2};
        System.out.println("Before Sorting: " + Arrays.toString(nums));

        doInsertionSort(nums);
        //as array is non-primitive so it is pass by reference so if we changed order of original array in a method, it will be reflected wherever 'nums' is.
        System.out.println("After Sorting: " + Arrays.toString(nums));
    }

    public static void doInsertionSort(int[] nums)
    {
        int n = nums.length;
        for(int i = 1; i < n; i++)  //start from 1st index and find correct point of insertion of 1st element in the part behind it(sorted part)
        {
            int key = nums[i];

            int j = i - 1;  //starting from just previous index of key and will go behind till either reaches 0th index or value at jth index found is less than key

            while(j >= 0 && nums[j] > key)  //we check previous indices of key until previous it is >= 0 AND the value of previous index is greater than key
                // so that we can shift previous element to right and keep doing this until these 2 conditions are true, this way we make place for our point of insertion
            {
                nums[j+1] = nums[j];    //shifting the jth element to next position
                j--;            //after shifting jth element, we move to previous element and check for the same 2 conditions and try making correct point of insertion for key
            }

            nums[j+1] = key;        //we put key at j+1 th index to put key at correct position, as we did j-- in the last iteration of while loop

        }
    }
}
