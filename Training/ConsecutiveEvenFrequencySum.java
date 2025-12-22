package Training;

import java.util.HashMap;
import java.util.Scanner;

public class ConsecutiveEvenFrequencySum
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();
        int result = findConsecutiveEvenFrequencySum(str);
        System.out.println(result);
    }

    public static int findConsecutiveEvenFrequencySum(String str)
    {
        //TC - O(n), SC - O(1)
        int ctr = 1;        //ctr is initialized with 1 as we start iteration from i = 1
        int sum = 0;
        for(int i = 1; i < str.length(); i++)
        {
            if(str.charAt(i - 1) != str.charAt(i))
            {
                if(ctr % 2 == 0)
                {
                    sum += ctr;
                }
                ctr = 1;    //ctr starts with 1
            }
            else
            {
                ctr++;
            }
        }

        //handling last group
        if(ctr %  2 == 0)
        {
            sum += ctr;
        }

        return sum;

        //Solution Using HashMap, TC - O(n), SC - O(n)
//        HashMap<Character, Integer> map = new HashMap<>();
//        for(char c : str.toCharArray())
//        {
//            map.put(c, map.getOrDefault(c, 0) + 1);
//        }
//
//        int sum = 0;
//        for(int freq : map.values())
//        {
//            if(freq % 2 == 0)
//            {
//                sum += freq;
//            }
//        }
//        return sum;
    }
}
