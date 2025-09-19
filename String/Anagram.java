package String;
/*
Two strings are anagrams if they contain the same characters with the same frequency, but possibly in a different order.
Example: "listen" and "silent" are anagrams.
*/

import java.util.Scanner;

public class Anagram
{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String str1 = sc.nextLine();
        String str2 = sc.nextLine();

        System.out.println(checkAnagram(str1, str2));
    }

    public static boolean checkAnagram(String str1, String str2)
    {
        if(str1.length() != str2.length()) return false;

        //constant auxiliary space which is not depending user input, so SC - O(n)
        int[] freq1 = new int[26];
        int[] freq2 = new int[26];

        for(int i = 0; i < str1.length(); i++)
        {
            freq1[str1.charAt(i) - 'a']++;
        }

        for(int i = 0; i < str2.length(); i++)
        {
            freq2[str2.charAt(i) - 'a']++;
        }

        for(int i = 0; i < freq1.length; i++)
        {
            if(freq1[i] != freq2[i]) return false;
        }
        return true;
    }
}

//TC - O(n)