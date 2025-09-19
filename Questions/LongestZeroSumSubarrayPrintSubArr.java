package Questions;

//      Sum:      0 1 3 6  0        //Empty array is also a subarray of any array, and sum of elements of empty subarray is 0
//     Array:------>1 2 3 -6
//     Index:    -1 0 1 2  3        //so we included a -1 index which technically represents before the 0th index and its corresponding sum is 0

//We'll use hashmap(key-value pairs) where keys->sum and values->indices
//The approach is that if we get the sum value which we have already got before, means the elements from that element(where we got sum value) to this element(where we agian got that sum value) sums to zero as it technically didn't contributed to the sum
//So the difference between the element's index (where we got same sum again) to that elements index (where we got the sum value earlier) gives the length of the zero sum subarray
//In above example: we start with sum = 0, then we start moving and summing next elements and checking if the sum value is already present in the hashmap.
//if not, we store the sum with it's index, if sum is already present then we don't store the sum value again but calculate the length of the zero sum subarray by taking the differences of the two indices

import java.util.HashMap;
import java.util.Scanner;


public class LongestZeroSumSubarrayPrintSubArr {

    public static int[] calcLongestZeroSumSubarray(int[] arr)
    {
        int len = arr.length;
        HashMap<Integer, Integer> map = new HashMap<>();        //since both sum and index are Integer

        int sum = 0;
        map.put(sum, -1);       //assigning -1 index against sum 0 (technically, at position before the start of the array)

        int lenOfSub = 0;
        int maxLenOfSub = 0;
        int startIndex = 0, lastIndex = 0;

        for(int i = 0; i < len; i++)
        {
            sum += arr[i];
            if(!map.containsKey(sum))
            {
                map.put(sum, i);
            }
            else
            {
                lenOfSub = i - map.get(sum);

                if(lenOfSub > maxLenOfSub)
                {
                    maxLenOfSub = lenOfSub;
                    startIndex = map.get(sum);
                    lastIndex = i;
                }
            }
        }

        int longestZeroSumSubLen = lastIndex - startIndex;
        int[] longestZeroSumSub = new int[longestZeroSumSubLen];
        int j = 0;
        for(int i = startIndex + 1; i <= lastIndex; i++)
        {
            longestZeroSumSub[j] = arr[i];
            j++;
        }


        return longestZeroSumSub;

    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int size = sc.nextInt();
        int[] arr = new int[size];
        for(int i = 0; i < size; i++)
        {
            arr[i] = sc.nextInt();
        }

        int[] longestZeroSumSub = calcLongestZeroSumSubarray(arr);
        for(int ele : longestZeroSumSub)
        {
            System.out.print(ele + " ");
        }

    }
}

