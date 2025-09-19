package String;

import java.util.Arrays;
import java.util.Scanner;

public class MaxRepeatingCharUsingFreqArray
{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine().toLowerCase();

        int[] freq = new int[26];   //frequency array
        for(int i = 0; i < str.length(); i++)
        {
            freq[str.charAt(i)-'a']++;
        }

        System.out.println(Arrays.toString(freq));

        int maxIndex = 0;
        int maxValue = Integer.MIN_VALUE;
        for(int i = 0; i < freq.length; i++)
        {
            if(freq[i] > maxValue)
            {
                maxValue = freq[i];
                maxIndex = i;
            }
        }

        System.out.println((char)(maxIndex+97));

    }

}
