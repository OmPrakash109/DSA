package TreeMap;

import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;

public class HashMapToTreeMap
{
    public static TreeMap<Integer, String> convertHashMapToTreeMap(Map<Integer, String> hashmap)
    {
        TreeMap<Integer, String> treemap = new TreeMap<>();

        for(Map.Entry<Integer, String> me : hashmap.entrySet())
        {
            int key = me.getKey();
            String value = me.getValue();
            treemap.put(key, value);

        }
        return treemap;
    }

    public static void main(String[] args)
    {
        Map<Integer, String> hm = new HashMap<>();

        hm.put(2, "Second");
        hm.put(1, "First");
        hm.put(3, "Third");
        hm.put(-1, "Minus one");

        TreeMap<Integer, String> treemap = convertHashMapToTreeMap(hm);

        for(Map.Entry<Integer, String> me : treemap.entrySet())
        {
            System.out.println(me.getKey() + " " + me.getValue());
        }
    }
}
