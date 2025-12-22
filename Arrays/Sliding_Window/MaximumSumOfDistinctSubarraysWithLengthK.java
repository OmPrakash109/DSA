package Arrays.Sliding_Window;

/*
Optimal Approach - Sliding Window (Dynamic-size) - As the question is asking to work or the segment of the array. Whenever we have to work on subarray/substring sliding window.

In sliding window, size of window is calculated using: right - left + 1

Although the size of the window is fixed(k), but we will not use fixed-size sliding window and will use dynamic-size sliding window.
This is because of the constraint that there should not be duplicates in the subarray(window), so if were to  only find the maximum sum of subarray of size k, then fixed-size sliding window would have worked, but here:
    - If we encounter a duplicate, then we have to shrink the window by moving the left pointer forward until the duplicate is removed from the window and thus dynamic-size window is being used.
    - Alongside this, we will use a HashSet to keep track of the elements in the current window, so that we know if current iteration element is already there in the window(has its duplicate) so that we can remove it by shrinking the window.


Approach - iterate the array - before updating maxSum, make sure there is no duplicate in window(using HashSet) and the window size is = k - for that, inside the loop, run a while loop until to shrink the array duplicate is removed (it would be executed on encountering duplicate) - and then we will add current element into the Set (to keep track of the element as it has entered the window) and also add it to currSum - then again we will have a while loop to shrink the array until size become = k - after that if size == k then we will update the maxSum as maxSum = Math.max(maxSum, currSum);


Approach expanded:

- 1. We will make variables left pointer variable to keep track of left end of the window, and also we will make two variables to keep track of current sum(currSum of type long) and maximum sum(maxSum of type long) of the window. We initialize left and currSum with 0 and maxSum with also 0(not Integer.MIN_VALUE) as in question is says that, "if no subarray meets the condition, return 0", so if if all windows are invalid, maxSum would never get updated and hence will return 0 at end. And the reason we kept currSum and maxSum of type long is, Sum of any window can be as big as k * 10^5 → with k ~ 10^5 the sum could be 10^10. So our currSum/maxSum must be a long (64-bit), not int.

- 2. Then we will start iterating in the array with right pointer variable(name of loop variable), wherein:
    - 3. First we run a while loop to shrink the array until duplicate it removed(this while loop will get executed if current iteration element has duplicate in the Set). Inside this while loop:
            - First we remove the element from the set, as we will remove the element from window by shrinking it and set has to keep track of only those elements that are there in the window
            - Then we will remove it/subtract it from current sum as it will no longer be part of window
            - and Then we shrink the window by moving left pointer forward by 1 (left++) (as the duplicate can be anywhere from start of the window till end, so we remove it with the help of left pointer by moving left pointer forward, which shrinks the array)

IMPORTANT: when we found duplicate which is nums[right], we don't just remove nums[right] from set as, if we do so, it will we removed duplicate from our 'set' but our left pointer variable would still point to index it was previously pointing to, in the window, and hence the duplicate would still exist in the window which mean that(for this q), the currSum will still have the contribution of duplicate element. SO, to make sure that the duplicate is removed from window, we run while loop shrink the array until the duplicate is removed, so that the duplicate's contribution is also removed from currSum.

    - 4. After control comes out of 'duplicate checking while loop', this means that duplicate is removed (if it was there) or we have not encountered duplicate, that means now the current iteration element will be part of the window, so we add it into the set (as we will add it into currSum, and it has become the part of window, and set must keep track of the elements window the window) and also we will add the element into the currSum;

    - 5.  Now, we run a while loop to shrink the window until the size of the window(right - left + 1) becomes equal to k (right - left + 1 >= k) to ensure that the window size(right - left + 1) is = k as we are gonna update the maxSum.

    - 6. After control comes out of the 'size checking while loop', Finally with the condition (right - left + 1 == k), we update the maxsSum = Math.max(maxSum, currSum).

    - 7. At last, after the for loop, we return the maxSum.
*/


public class MaximumSumOfDistinctSubarraysWithLengthK {
    public static void main(String[] args) {

    }
}














/*
class Solution {
    public long maximumSubarraySum(int[] nums, int k) {
        //1. Defining the left pointer variable and other acc to need of the question
        int n = nums.length;
        int left = 0;
        long currSum = 0;       //we declare both currSum and maxSum as 'long' and not int
        long maxSum = 0;      //initialize maxSum with 0 (not Integer.MIN_VALUE) as in question, it says " If no subarray meets the conditions, return 0", so if all window are invalid and maxSum is never updated, then we must return 0.
        Set<Integer> set = new HashSet<>();

        //2. Iterating through the array
        for(int right = 0; right < n; right++)
        {
            //3. First remove the duplicate from current window by shrinking the window(moving left pointer variable forward), if current window has duplicate of current iteration element
            while(set.contains(nums[right]))
            {
                set.remove(nums[left]);
                currSum -= nums[left];          //as the duplicate can be anywhere from start of window till end, so we remove it with the help of left pointer for moving left pointer forward, which shrinks the array
                left++;     //shrinking the window/removing the left end element of the window by moving left pointer variable forward by 1.
            }

            //4. After duplicate check logic, we will simply add current iteration element into set and add in currSum as it has become the part of window
            set.add(nums[right]);
            currSum += nums[right];

            //5. After adding current iteration element into window, before we update maxSum, we have to make sure the window size is k, so we run a while loop until size of window(right - left + 1) becomes k
            while(right - left + 1 > k)
            {
                //for shrinking window, again, removing duplicate from set, remove it from currSum and move left pointer variable forward by 1
                set.remove(nums[left]);
                currSum -= nums[left];
                left++;
            }

            //6. Finally, we update the maxSum on checking if current window size is k(as in beginning window size is less than k, so first we check size, then update)
            if(right - left + 1 == k)
            {
                maxSum = Math.max(maxSum, currSum);
            }
        }

        return maxSum;      //7. at end, we return maxSum which will have the max sum of distinct subarray of size k.
    }
}


TC - O(N) - as window will slide through each element exactly once as we are traversing through each element exactly once with for loop
SC - O(k) - as we are making HashMap, and it can have at max the number of elements in the window.
*/

