package PrepInsta.Hashing;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;

public class ForEachLoop
{
    public static void main(String[] args)
    {
        //working with arrays
        int[] arr = {3, 2, 5, 1, 4};
        for(int val : arr)
        {
            System.out.println(val);
        }

        //working with ArrayList
        ArrayList<String> list = new ArrayList<>();
        list.add("A");
        list.add("B");
        list.add("C");
        for(String s : list)
        {
            System.out.print(s + " ");
        }
        System.out.println();

        //working with HashSet
        HashSet<Character> set = new HashSet<>();
        set.add('a');
        set.add('@');
        set.add('$');
        set.add('%');
        set.add('&');
        set.add('*');
        set.add('$');
        set.add('#');
        for(char c : set)
        {
            System.out.print(c + " ");
        }
        System.out.println();

        //working with HashMap
        HashMap<String, String> map = new HashMap<>();
        map.put("key1", "value1");
        map.put("key1", "value2");
        map.put("key3", "value3");
        for(Map.Entry<String, String> me : map.entrySet())
        {
            System.out.println("Key: " + me.getKey() + " Value: " + me.getValue());
        }

        System.out.println(map.keySet());
        System.out.println(map.values());
        System.out.println(map.entrySet());

    }
}
