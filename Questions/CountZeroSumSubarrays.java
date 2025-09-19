package Questions;

import java.util.Scanner;
import java.util.HashMap;

public class CountZeroSumSubarrays {

    public static int numOfZeroSumSubarrays(int[] arr)
    {
        int len = arr.length;
        HashMap<Integer, Integer> map = new HashMap<>();    //If we want to count the number of subarrays with zero sum, we will store frequency of sum against sum, means key --> sum, value --> frequency

        int sum = 0;
        map.put(sum, 1);   //Initially we are putting 1 frequency for sum = 0, which technically is before the start of the array

        int count = 0;
        for(int i = 0;i < len; i++)
        {
            sum += arr[i];
            if(!map.containsKey(sum))
            {
                map.put(sum, 1);
            }
            else
            {                                // not adding +1 but previous frequency of sum as for example, if 7 comes 2nd time then count will have +1 so becomes 2 but if 7 comes 3rd time than count will become 2 + 1 = 3 as 3rd 7 pairs with both previous 7s  (and 1st and 2nd 7 pair was there already so 2 + 1 = 3)
                count += map.get(sum);      //adding previous frequency of the sum (if it comes again) to count
                map.put(sum, map.get(sum) + 1);     //if sum is already there than put that sum's frequency as its previous frequency + 1 (in Hashmap, keys are unique so that particular sum's value will only update)
            }
        }
        return count;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int size = sc.nextInt();
        int[] arr = new int[size];

        for(int i = 0; i < size; i++)
        {
            arr[i] = sc.nextInt();
        }

        System.out.println(numOfZeroSumSubarrays(arr));


    }
}
