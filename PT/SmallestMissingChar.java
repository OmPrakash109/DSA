package PT;

import java.util.HashSet;
import java.util.Set;

public class SmallestMissingChar
{
    public static void main(String[] args) {

    }

    public static char findSmallestCharThatsNotPresent(String str)
    {
        Set<Character> set = new HashSet<>();       //HashSet and not HashMap as we just have to perform look up and don't have to store indices

        for(char ch : str.toCharArray())
        {
            if(!set.contains(ch)) set.add(ch);
        }

        for(char c = 'a'; c <= 'z'; c++)
        {
            if(!set.contains(c)) return c;
        }
        return '1';
    }
}
